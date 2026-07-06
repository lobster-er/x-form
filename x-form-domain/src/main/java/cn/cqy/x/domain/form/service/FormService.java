package cn.cqy.x.domain.form.service;

import cn.cqy.x.domain.form.adapter.repository.IFormRepository;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormField;
import cn.cqy.x.domain.form.model.valobj.FormStatus;
import cn.cqy.x.types.enums.ResponseCode;
import cn.cqy.x.types.exception.AppException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 表单领域服务
 */
@Service
public class FormService {

    @Autowired
    private IFormRepository formRepository;

    /**
     * 创建表单
     */
    public String create(String title, String description, List<FormField> fields) {
        if (StringUtils.isBlank(title)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), "表单标题不能为空");
        }
        String formId = newFormId();
        FormAggregate form = FormAggregate.builder()
                .formId(formId)
                .title(title)
                .description(description == null ? "" : description)
                .fields(fields == null ? List.of() : fields)
                .status(FormStatus.DRAFT)
                .createTime(new Date())
                .updateTime(new Date())
                .build();
        formRepository.save(form);
        return formId;
    }

    /**
     * 更新表单
     */
    public void update(String formId, String title, String description, List<FormField> fields) {
        FormAggregate exist = formRepository.queryByFormId(formId);
        if (exist == null) {
            throw new AppException(ResponseCode.FORM_NOT_FOUND.getCode(), ResponseCode.FORM_NOT_FOUND.getInfo());
        }
        if (StringUtils.isNotBlank(title)) {
            exist.setTitle(title);
        }
        exist.setDescription(description == null ? "" : description);
        exist.setFields(fields == null ? List.of() : fields);
        exist.setUpdateTime(new Date());
        formRepository.save(exist);
    }

    /**
     * 发布表单
     */
    public void publish(String formId) {
        FormAggregate exist = mustExist(formId);
        if (exist.getStatus() == FormStatus.CLOSED) {
            throw new AppException(ResponseCode.FORM_CLOSED.getCode(), "已关闭的表单不能发布");
        }
        formRepository.updateStatus(formId, FormStatus.PUBLISHED);
    }

    /**
     * 关闭表单
     */
    public void close(String formId) {
        mustExist(formId);
        formRepository.updateStatus(formId, FormStatus.CLOSED);
    }

    public FormAggregate getById(String formId) {
        return mustExist(formId);
    }

    public List<FormAggregate> list(int page, int size) {
        return formRepository.queryList(Math.max(page, 1), Math.max(size, 1));
    }

    public long countAll() {
        return formRepository.countAll();
    }

    private FormAggregate mustExist(String formId) {
        FormAggregate form = formRepository.queryByFormId(formId);
        if (form == null) {
            throw new AppException(ResponseCode.FORM_NOT_FOUND.getCode(), ResponseCode.FORM_NOT_FOUND.getInfo());
        }
        return form;
    }

    private String newFormId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

}
