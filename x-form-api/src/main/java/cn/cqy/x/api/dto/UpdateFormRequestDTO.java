package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 更新表单请求
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateFormRequestDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String formId;

    private String title;

    private String description;

    private List<FormFieldDTO> fields;

}
