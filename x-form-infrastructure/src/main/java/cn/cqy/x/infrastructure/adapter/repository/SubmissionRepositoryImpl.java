package cn.cqy.x.infrastructure.adapter.repository;

import cn.cqy.x.domain.form.adapter.repository.ISubmissionRepository;
import cn.cqy.x.domain.form.model.entity.SubmissionEntity;
import cn.cqy.x.infrastructure.dao.ISubmissionDao;
import cn.cqy.x.infrastructure.dao.po.SubmissionPO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 表单提交仓储实现
 */
@Repository
public class SubmissionRepositoryImpl implements ISubmissionRepository {

    @Autowired
    private ISubmissionDao submissionDao;

    @Override
    public void save(SubmissionEntity submission) {
        SubmissionPO po = SubmissionPO.builder()
                .submissionId(submission.getSubmissionId())
                .formId(submission.getFormId())
                .submitterName(submission.getSubmitterName())
                .dataJson(JSON.toJSONString(submission.getData()))
                .createTime(submission.getCreateTime())
                .build();
        submissionDao.insert(po);
    }

    @Override
    public SubmissionEntity queryBySubmissionId(String submissionId) {
        SubmissionPO po = submissionDao.selectBySubmissionId(submissionId);
        return po == null ? null : toEntity(po);
    }

    @Override
    public List<SubmissionEntity> queryListByFormId(String formId, int page, int size) {
        int offset = (page - 1) * size;
        return submissionDao.selectListByFormId(formId, offset, size).stream()
                .map(SubmissionRepositoryImpl::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public long countByFormId(String formId) {
        return submissionDao.countByFormId(formId);
    }

    private static SubmissionEntity toEntity(SubmissionPO po) {
        Map<String, Object> data = null;
        if (po.getDataJson() != null && !po.getDataJson().isEmpty()) {
            data = JSON.parseObject(po.getDataJson(), new TypeReference<Map<String, Object>>() {
            });
        }
        return SubmissionEntity.builder()
                .submissionId(po.getSubmissionId())
                .formId(po.getFormId())
                .submitterName(po.getSubmitterName())
                .data(data)
                .createTime(po.getCreateTime())
                .build();
    }

}
