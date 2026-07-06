package cn.cqy.x.domain.form.service;

import cn.cqy.x.domain.form.adapter.repository.IFormRepository;
import cn.cqy.x.domain.form.adapter.repository.ISubmissionRepository;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.entity.SubmissionEntity;
import cn.cqy.x.domain.form.model.valobj.FormField;
import cn.cqy.x.domain.form.model.valobj.FormStatus;
import cn.cqy.x.types.enums.ResponseCode;
import cn.cqy.x.types.exception.AppException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 表单提交领域服务
 */
@Service
public class SubmissionService {

    @Autowired
    private IFormRepository formRepository;

    @Autowired
    private ISubmissionRepository submissionRepository;

    /**
     * 用户提交表单
     */
    public String submit(String formId, String submitterName, Map<String, Object> data) {
        FormAggregate form = formRepository.queryByFormId(formId);
        if (form == null) {
            throw new AppException(ResponseCode.FORM_NOT_FOUND.getCode(), ResponseCode.FORM_NOT_FOUND.getInfo());
        }
        if (form.getStatus() == FormStatus.DRAFT) {
            throw new AppException(ResponseCode.FORM_NOT_PUBLISHED.getCode(), ResponseCode.FORM_NOT_PUBLISHED.getInfo());
        }
        if (form.getStatus() == FormStatus.CLOSED) {
            throw new AppException(ResponseCode.FORM_CLOSED.getCode(), ResponseCode.FORM_CLOSED.getInfo());
        }
        validate(form.getFields(), data);

        String submissionId = UUID.randomUUID().toString().replace("-", "");
        SubmissionEntity submission = SubmissionEntity.builder()
                .submissionId(submissionId)
                .formId(formId)
                .submitterName(submitterName == null ? "" : submitterName)
                .data(data == null ? Map.of() : data)
                .createTime(new Date())
                .build();
        submissionRepository.save(submission);
        return submissionId;
    }

    public SubmissionEntity getById(String submissionId) {
        SubmissionEntity submission = submissionRepository.queryBySubmissionId(submissionId);
        if (submission == null) {
            throw new AppException(ResponseCode.FORM_NOT_FOUND.getCode(), "提交记录不存在");
        }
        return submission;
    }

    public List<SubmissionEntity> listByForm(String formId, int page, int size) {
        return submissionRepository.queryListByFormId(formId, Math.max(page, 1), Math.max(size, 1));
    }

    public long countByForm(String formId) {
        return submissionRepository.countByFormId(formId);
    }

    /**
     * 必填校验
     */
    private void validate(List<FormField> fields, Map<String, Object> data) {
        if (fields == null || fields.isEmpty()) {
            return;
        }
        for (FormField field : fields) {
            if (Boolean.TRUE.equals(field.getRequired())) {
                Object value = data == null ? null : data.get(field.getKey());
                if (value == null || (value instanceof String s && StringUtils.isBlank(s))) {
                    throw new AppException(ResponseCode.FORM_FIELD_ERROR.getCode(),
                            "字段【" + field.getLabel() + "】为必填项");
                }
            }
        }
    }

}
