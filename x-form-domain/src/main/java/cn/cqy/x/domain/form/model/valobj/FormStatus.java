package cn.cqy.x.domain.form.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 表单状态
 */
@Getter
@AllArgsConstructor
public enum FormStatus {

    DRAFT(0, "草稿"),
    PUBLISHED(1, "已发布"),
    CLOSED(2, "已关闭");

    private final int code;
    private final String desc;

    public static FormStatus of(Integer code) {
        if (code == null) {
            return DRAFT;
        }
        for (FormStatus s : values()) {
            if (s.code == code) {
                return s;
            }
        }
        return DRAFT;
    }
}
