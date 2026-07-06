package cn.cqy.x.trigger.http;

import cn.cqy.x.api.dto.FormDTO;
import cn.cqy.x.api.dto.SubmitFormRequestDTO;
import cn.cqy.x.api.response.Response;
import cn.cqy.x.cases.IFormCaseService;
import cn.cqy.x.cases.ISubmissionCaseService;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormStatus;
import cn.cqy.x.types.enums.ResponseCode;
import cn.cqy.x.types.exception.AppException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端表单接口
 */
@RestController
@RequestMapping("/api/form")
public class FormController {

    @Autowired
    private IFormCaseService formCaseService;

    @Autowired
    private ISubmissionCaseService submissionCaseService;

    /**
     * 获取表单信息（仅已发布）
     */
    @GetMapping("/info")
    public Response<FormDTO> info(@RequestParam String formId) {
        FormAggregate form = formCaseService.getById(formId);
        if (form.getStatus() != FormStatus.PUBLISHED) {
            throw new AppException(ResponseCode.FORM_NOT_PUBLISHED.getCode(),
                    form.getStatus() == FormStatus.CLOSED
                            ? ResponseCode.FORM_CLOSED.getInfo()
                            : ResponseCode.FORM_NOT_PUBLISHED.getInfo());
        }
        return Results.ok(FormAssembler.toFormDTO(form));
    }

    /**
     * 用户提交表单
     */
    @PostMapping("/submit")
    public Response<String> submit(@RequestBody SubmitFormRequestDTO request) {
        String submissionId = submissionCaseService.submit(request.getFormId(),
                request.getSubmitterName(), request.getData());
        return Results.ok(submissionId);
    }

}
