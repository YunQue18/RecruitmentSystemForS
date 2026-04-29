package com.cn.start.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cn.start.entity.Company;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CompanyMapper extends BaseMapper<Company> {
    @Delete("delete from company where user_id = #{userId}")
    void deleteByUserId(String userId);
}
