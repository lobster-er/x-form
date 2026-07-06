package cn.cqy.x.trigger.http;

import cn.cqy.x.api.dto.CreateFormRequestDTO;
import cn.cqy.x.api.dto.FormDTO;
import cn.cqy.x.api.dto.FormListItemDTO;
import cn.cqy.x.api.dto.PageDTO;
import cn.cqy.x.api.dto.SubmissionDTO;
import cn.cqy.x.api.dto.UpdateFormRequestDTO;
import cn.cqy.x.api.response.Response;
import cn.cqy.x.cases.IFormCaseService;
import cn.cqy.x.cases.ISubmissionCaseService;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.entity.SubmissionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 管理端表单接口
 */
@RestController
@RequestMapping("/api/admin/form")
public class AdminFormController {

    @Autowired
    private IFormCaseService formCaseService;

    @Autowired
    private ISubmissionCaseService submissionCaseService;

    @PostMapping("/create")
    public Response<String> create(@RequestBody CreateFormRequestDTO request) {
        String formId = formCaseService.create(request.getTitle(), request.getDescription(),
                FormAssembler.toFields(request.getFields()));
        return Results.ok(formId);
    }

    @PostMapping("/update")
    public Response<Void> update(@RequestBody UpdateFormRequestDTO request) {
        formCaseService.update(request.getFormId(), request.getTitle(), request.getDescription(),
                FormAssembler.toFields(request.getFields()));
        return Results.ok();
    }

    @PostMapping("/publish")
    public Response<Void> publish(@RequestParam String formId) {
        formCaseService.publish(formId);
        return Results.ok();
    }

    @PostMapping("/close")
    public Response<Void> close(@RequestParam String formId) {
        formCaseService.close(formId);
        return Results.ok();
    }

    @GetMapping("/detail")
    public Response<FormDTO> detail(@RequestParam String formId) {
        FormAggregate form = formCaseService.getById(formId);
        return Results.ok(FormAssembler.toFormDTO(form));
    }

    @GetMapping("/list")
    public Response<PageDTO<FormListItemDTO>> list(@RequestParam(defaultValue = "1") int page,
                                                    @RequestParam(defaultValue = "10") int size) {
        List<FormAggregate> forms = formCaseService.list(page, size);
        List<FormListItemDTO> items = forms.stream()
                .map(f -> FormAssembler.toListItem(f, submissionCaseService.countByForm(f.getFormId())))
                .toList();
        PageDTO<FormListItemDTO> pageDTO = PageDTO.<FormListItemDTO>builder()
                .list(items)
                .total(formCaseService.countAll())
                .page(page)
                .size(size)
                .build();
        return Results.ok(pageDTO);
    }

    @GetMapping("/submission/list")
    public Response<PageDTO<SubmissionDTO>> submissionList(@RequestParam String formId,
                                                            @RequestParam(defaultValue = "1") int page,
                                                            @RequestParam(defaultValue = "10") int size) {
        List<SubmissionEntity> submissions = submissionCaseService.listByForm(formId, page, size);
        List<SubmissionDTO> items = submissions.stream().map(FormAssembler::toSubmissionDTO).toList();
        PageDTO<SubmissionDTO> pageDTO = PageDTO.<SubmissionDTO>builder()
                .list(items)
                .total(submissionCaseService.countByForm(formId))
                .page(page)
                .size(size)
                .build();
        return Results.ok(pageDTO);
    }

    @GetMapping("/submission/detail")
    public Response<SubmissionDTO> submissionDetail(@RequestParam String submissionId) {
        SubmissionEntity submission = submissionCaseService.getById(submissionId);
        return Results.ok(FormAssembler.toSubmissionDTO(submission));
    }

}
