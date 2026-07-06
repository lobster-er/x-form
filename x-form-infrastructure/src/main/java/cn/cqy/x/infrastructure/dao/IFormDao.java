package cn.cqy.x.infrastructure.dao;

import cn.cqy.x.infrastructure.dao.po.FormPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 表单 MyBatis 映射
 */
@Mapper
public interface IFormDao {

    int insert(FormPO po);

    int updateByFormId(FormPO po);

    FormPO selectByFormId(@Param("formId") String formId);

    List<FormPO> selectList(@Param("offset") int offset, @Param("size") int size);

    long countAll();

    int updateStatus(@Param("formId") String formId, @Param("status") int status, @Param("updateTime") Date updateTime);

}
