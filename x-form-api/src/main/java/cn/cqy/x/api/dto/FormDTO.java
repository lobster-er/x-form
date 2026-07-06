package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 表单详情
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String formId;

    private String title;

    private String description;

    private List<FormFieldDTO> fields;

    /** 0草稿 1已发布 2已关闭 */
    private Integer status;

    private String statusDesc;

    private String createTime;

    private String updateTime;

}
