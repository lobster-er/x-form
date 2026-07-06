package cn.cqy.x.cases;

import cn.cqy.x.domain.form.model.entity.SubmissionEntity;

import java.util.List;
import java.util.Map;

/**
 * 表单提交用例服务
 */
public interface ISubmissionCaseService {

    String submit(String formId, String submitterName, Map<String, Object> data);

    SubmissionEntity getById(String submissionId);

    List<SubmissionEntity> listByForm(String formId, int page, int size);

    long countByForm(String formId);

}
