package cn.cqy.x.trigger.http;

import cn.cqy.x.api.dto.FormDTO;
import cn.cqy.x.api.dto.FormFieldDTO;
import cn.cqy.x.api.dto.FormListItemDTO;
import cn.cqy.x.api.dto.SubmissionDTO;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.entity.SubmissionEntity;
import cn.cqy.x.domain.form.model.valobj.FormField;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 领域对象与 API DTO 互转
 */
public final class FormAssembler {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private FormAssembler() {
    }

    public static List<FormField> toFields(List<FormFieldDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return List.of();
        }
        List<FormField> fields = new ArrayList<>(dtos.size());
        for (FormFieldDTO d : dtos) {
            fields.add(FormField.builder()
                    .key(d.getKey())
                    .label(d.getLabel())
                    .type(d.getType())
                    .required(d.getRequired())
                    .placeholder(d.getPlaceholder())
                    .options(d.getOptions())
                    .build());
        }
        return fields;
    }

    public static List<FormFieldDTO> toFieldDTOs(List<FormField> fields) {
        if (fields == null || fields.isEmpty()) {
            return List.of();
        }
        List<FormFieldDTO> dtos = new ArrayList<>(fields.size());
        for (FormField f : fields) {
            dtos.add(FormFieldDTO.builder()
                    .key(f.getKey())
                    .label(f.getLabel())
                    .type(f.getType())
                    .required(f.getRequired())
                    .placeholder(f.getPlaceholder())
                    .options(f.getOptions())
                    .build());
        }
        return dtos;
    }

    public static FormDTO toFormDTO(FormAggregate f) {
        return FormDTO.builder()
                .formId(f.getFormId())
                .title(f.getTitle())
                .description(f.getDescription())
                .fields(toFieldDTOs(f.getFields()))
                .status(f.getStatus().getCode())
                .statusDesc(f.getStatus().getDesc())
                .createTime(fmt(f.getCreateTime()))
                .updateTime(fmt(f.getUpdateTime()))
                .build();
    }

    public static FormListItemDTO toListItem(FormAggregate f, long submissionCount) {
        return FormListItemDTO.builder()
                .formId(f.getFormId())
                .title(f.getTitle())
                .status(f.getStatus().getCode())
                .statusDesc(f.getStatus().getDesc())
                .fieldCount(f.getFields() == null ? 0 : f.getFields().size())
                .submissionCount(submissionCount)
                .createTime(fmt(f.getCreateTime()))
                .build();
    }

    public static SubmissionDTO toSubmissionDTO(SubmissionEntity s) {
        Map<String, Object> data = s.getData();
        return SubmissionDTO.builder()
                .submissionId(s.getSubmissionId())
                .formId(s.getFormId())
                .submitterName(s.getSubmitterName())
                .data(data == null ? Map.of() : data)
                .createTime(fmt(s.getCreateTime()))
                .build();
    }

    public static String fmt(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().format(FMT);
    }

}
