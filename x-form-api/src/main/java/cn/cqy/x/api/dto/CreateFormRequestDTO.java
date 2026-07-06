package cn.cqy.x.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 创建表单请求
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateFormRequestDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;

    private String description;

    private List<FormFieldDTO> fields;

}
