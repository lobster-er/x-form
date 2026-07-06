package cn.cqy.x.types.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum ResponseCode {

    SUCCESS("0000", "成功"),
    UN_ERROR("0001", "未知失败"),
    ILLEGAL_PARAMETER("0002", "非法参数"),
    FORM_NOT_FOUND("0003", "表单不存在"),
    FORM_NOT_PUBLISHED("0004", "表单未发布"),
    FORM_CLOSED("0005", "表单已关闭"),
    SUBMISSION_FAIL("0006", "提交失败"),
    TOKEN_INVALID("0007", "访问令牌无效"),
    FORM_FIELD_ERROR("0008", "字段校验失败"),
    ;

    private String code;
    private String info;

}
