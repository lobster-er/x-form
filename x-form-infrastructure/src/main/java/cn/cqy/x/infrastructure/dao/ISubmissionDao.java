package cn.cqy.x.infrastructure.dao;

import cn.cqy.x.infrastructure.dao.po.SubmissionPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 表单提交 MyBatis 映射
 */
@Mapper
public interface ISubmissionDao {

    int insert(SubmissionPO po);

    SubmissionPO selectBySubmissionId(@Param("submissionId") String submissionId);

    List<SubmissionPO> selectListByFormId(@Param("formId") String formId,
                                          @Param("offset") int offset,
                                          @Param("size") int size);

    long countByFormId(@Param("formId") String formId);

}
