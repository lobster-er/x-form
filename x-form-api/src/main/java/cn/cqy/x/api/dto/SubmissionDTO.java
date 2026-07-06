package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Map;

/**
 * 提交记录详情
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String submissionId;

    private String formId;

    private String submitterName;

    private Map<String, Object> data;

    private String createTime;

}
