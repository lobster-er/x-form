package cn.cqy.x.cases.form;

import cn.cqy.x.cases.IFormCaseService;
import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormField;
import cn.cqy.x.domain.form.service.FormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 表单用例服务实现
 */
@Service
public class FormCaseService implements IFormCaseService {

    @Autowired
    private FormService formService;

    @Override
    public String create(String title, String description, List<FormField> fields) {
        return formService.create(title, description, fields);
    }

    @Override
    public void update(String formId, String title, String description, List<FormField> fields) {
        formService.update(formId, title, description, fields);
    }

    @Override
    public void publish(String formId) {
        formService.publish(formId);
    }

    @Override
    public void close(String formId) {
        formService.close(formId);
    }

    @Override
    public FormAggregate getById(String formId) {
        return formService.getById(formId);
    }

    @Override
    public List<FormAggregate> list(int page, int size) {
        return formService.list(page, size);
    }

    @Override
    public long countAll() {
        return formService.countAll();
    }

}
