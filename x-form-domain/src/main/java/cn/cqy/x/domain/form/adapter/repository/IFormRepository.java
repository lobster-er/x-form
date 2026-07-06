package cn.cqy.x.domain.form.adapter.repository;

import cn.cqy.x.domain.form.model.aggregate.FormAggregate;
import cn.cqy.x.domain.form.model.valobj.FormStatus;

import java.util.List;

/**
 * 表单仓储端口
 */
public interface IFormRepository {

    /** 根据 formId 查询表单 */
    FormAggregate queryByFormId(String formId);

    /** 分页查询表单列表（不含字段详情，列表展示用） */
    List<FormAggregate> queryList(int page, int size);

    /** 表单总数 */
    long countAll();

    /** 保存表单（新增或更新） */
    void save(FormAggregate form);

    /** 更新表单状态 */
    void updateStatus(String formId, FormStatus status);

}
