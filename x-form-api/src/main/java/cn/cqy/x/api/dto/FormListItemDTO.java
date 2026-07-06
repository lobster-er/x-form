package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 表单列表项
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormListItemDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String formId;

    private String title;

    /** 0草稿 1已发布 2已关闭 */
    private Integer status;

    private String statusDesc;

    /** 字段数量 */
    private Integer fieldCount;

    /** 提交数量 */
    private Long submissionCount;

    private String createTime;

}
