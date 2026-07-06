package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Map;

/**
 * 用户填写提交请求
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitFormRequestDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String formId;

    private String submitterName;

    /** key 为字段 key，value 为答案 */
    private Map<String, Object> data;

}
