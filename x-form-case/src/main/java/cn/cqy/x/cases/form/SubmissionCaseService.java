package cn.cqy.x.cases.form;

import cn.cqy.x.cases.ISubmissionCaseService;
import cn.cqy.x.domain.form.model.entity.SubmissionEntity;
import cn.cqy.x.domain.form.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 表单提交用例服务实现
 */
@Service
public class SubmissionCaseService implements ISubmissionCaseService {

    @Autowired
    private SubmissionService submissionService;

    @Override
    public String submit(String formId, String submitterName, Map<String, Object> data) {
        return submissionService.submit(formId, submitterName, data);
    }

    @Override
    public SubmissionEntity getById(String submissionId) {
        return submissionService.getById(submissionId);
    }

    @Override
    public List<SubmissionEntity> listByForm(String formId, int page, int size) {
        return submissionService.listByForm(formId, page, size);
    }

    @Override
    public long countByForm(String formId) {
        return submissionService.countByForm(formId);
    }

}
