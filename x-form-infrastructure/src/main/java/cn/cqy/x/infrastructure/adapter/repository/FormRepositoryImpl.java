package cn.cqy.x.infrastructure.adapter.repository;

import cn.cqy.x.domain.form.adapter.repository.IFormRepository;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormField;
import cn.cqy.x.domain.form.model.valobj.FormStatus;
import cn.cqy.x.infrastructure.dao.IFormDao;
import cn.cqy.x.infrastructure.dao.po.FormPO;
import cn.cqy.x.infrastructure.redis.IRedisService;
import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 表单仓储实现
 */
@Repository
public class FormRepositoryImpl implements IFormRepository {

    private static final Logger log = LoggerFactory.getLogger(FormRepositoryImpl.class);
    private static final String CACHE_KEY_PREFIX = "form:info:";
    private static final long CACHE_TTL = 120L;

    @Autowired
    private IFormDao formDao;

    @Autowired
    private IRedisService redisService;

    @Override
    public FormAggregate queryByFormId(String formId) {
        String cacheKey = CACHE_KEY_PREFIX + formId;
        try {
            String cached = redisService.get(cacheKey);
            if (cached != null) {
                return JSON.parseObject(cached, FormAggregate.class);
            }
        } catch (Exception e) {
            log.warn("读取表单缓存失败 formId={}, 降级查库", formId, e);
        }
        FormPO po = formDao.selectByFormId(formId);
        if (po == null) {
            return null;
        }
        FormAggregate aggregate = toAggregate(po);
        try {
            redisService.set(cacheKey, JSON.toJSONString(aggregate), CACHE_TTL);
        } catch (Exception e) {
            log.warn("写入表单缓存失败 formId={}", formId, e);
        }
        return aggregate;
    }

    @Override
    public List<FormAggregate> queryList(int page, int size) {
        int offset = (page - 1) * size;
        List<FormPO> pos = formDao.selectList(offset, size);
        return pos.stream().map(FormRepositoryImpl::toAggregate).collect(Collectors.toList());
    }

    @Override
    public long countAll() {
        return formDao.countAll();
    }

    @Override
    public void save(FormAggregate form) {
        FormPO existing = formDao.selectByFormId(form.getFormId());
        FormPO po = toPO(form);
        if (existing == null) {
            formDao.insert(po);
        } else {
            po.setId(existing.getId());
            formDao.updateByFormId(po);
        }
        invalidate(form.getFormId());
    }

    @Override
    public void updateStatus(String formId, FormStatus status) {
        formDao.updateStatus(formId, status.getCode(), new Date());
        invalidate(formId);
    }

    private void invalidate(String formId) {
        try {
            redisService.del(CACHE_KEY_PREFIX + formId);
        } catch (Exception e) {
            log.warn("失效表单缓存失败 formId={}", formId, e);
        }
    }

    private static FormAggregate toAggregate(FormPO po) {
        List<FormField> fields = null;
        if (po.getFieldsJson() != null && !po.getFieldsJson().isEmpty()) {
            fields = JSON.parseArray(po.getFieldsJson(), FormField.class);
        }
        return FormAggregate.builder()
                .formId(po.getFormId())
                .title(po.getTitle())
                .description(po.getDescription())
                .fields(fields)
                .status(FormStatus.of(po.getStatus()))
                .createTime(po.getCreateTime())
                .updateTime(po.getUpdateTime())
                .build();
    }

    private static FormPO toPO(FormAggregate form) {
        return FormPO.builder()
                .formId(form.getFormId())
                .title(form.getTitle())
                .description(form.getDescription())
                .fieldsJson(JSON.toJSONString(form.getFields()))
                .status(form.getStatus().getCode())
                .createTime(form.getCreateTime() == null ? new Date() : form.getCreateTime())
                .updateTime(new Date())
                .build();
    }

}
