package cn.cqy.x.domain.form.adapter.repository;

import cn.cqy.x.domain.form.model.entity.SubmissionEntity;

import java.util.List;

/**
 * 表单提交仓储端口
 */
public interface ISubmissionRepository {

    /** 保存提交记录 */
    void save(SubmissionEntity submission);

    /** 根据 submissionId 查询提交记录 */
    SubmissionEntity queryBySubmissionId(String submissionId);

    /** 分页查询某表单的提交记录 */
    List<SubmissionEntity> queryListByFormId(String formId, int page, int size);

    /** 某表单的提交总数 */
    long countByFormId(String formId);

}
