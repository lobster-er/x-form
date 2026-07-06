package cn.cqy.x.domain.form.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 表单提交记录（实体）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private String submissionId;

    private String formId;

    private String submitterName;

    /** key 为字段 key，value 为答案 */
    private Map<String, Object> data;

    private Date createTime;

}
