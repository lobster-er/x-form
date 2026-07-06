package cn.cqy.x.domain.form.model.aggregate;

import cn.cqy.x.domain.form.model.valobj.FormField;
import cn.cqy.x.domain.form.model.valobj.FormStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 表单聚合根
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormAggregate implements Serializable {

    private static final long serialVersionUID = 1L;

    private String formId;

    private String title;

    private String description;

    private List<FormField> fields;

    private FormStatus status;

    private Date createTime;

    private Date updateTime;

}
