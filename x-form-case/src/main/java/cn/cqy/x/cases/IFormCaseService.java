package cn.cqy.x.cases;

import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormField;

import java.util.List;

/**
 * 表单用例服务
 */
public interface IFormCaseService {

    String create(String title, String description, List<FormField> fields);

    void update(String formId, String title, String description, List<FormField> fields);

    void publish(String formId);

    void close(String formId);

    FormAggregate getById(String formId);

    List<FormAggregate> list(int page, int size);

    long countAll();

}
