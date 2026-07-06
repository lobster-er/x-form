package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 表单字段定义（API 契约）
 * type 取值：text textarea number radio checkbox select date
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormFieldDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 字段标识，表单内唯一，用于答案对齐 */
    private String key;

    /** 字段标题 */
    private String label;

    /** 字段类型 */
    private String type;

    /** 是否必填 */
    private Boolean required;

    /** 占位提示 */
    private String placeholder;

    /** 选项（radio/checkbox/select 使用） */
    private List<String> options;

}
