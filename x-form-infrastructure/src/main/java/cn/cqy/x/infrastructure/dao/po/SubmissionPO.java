package cn.cqy.x.infrastructure.dao.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 表单提交记录持久化对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionPO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String submissionId;

    private String formId;

    private String submitterName;

    private String dataJson;

    private Date createTime;

}
