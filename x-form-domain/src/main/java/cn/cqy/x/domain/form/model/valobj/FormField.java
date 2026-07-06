package cn.cqy.x.domain.form.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 表单字段（值对象）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormField implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 字段标识，表单内唯一 */
    private String key;

    /** 字段标题 */
    private String label;

    /** 字段类型：text textarea number radio checkbox select date */
    private String type;

    /** 是否必填 */
    private Boolean required;

    /** 占位提示 */
    private String placeholder;

    /** 选项（radio/checkbox/select 使用） */
    private List<String> options;

}
