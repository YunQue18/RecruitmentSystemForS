package com.cn.start.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cn.start.entity.Thing;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ThingMapper extends BaseMapper<Thing> {
//    List<Thing> getList();
//    boolean update(Thing thing);
    @Select("SELECT title from company where id = #{id}")
    String selectCompanyName(String id);

    @Update("UPDATE thing set pv = #{pv} where id = #{id}")
    void updatePv(String pv, Long id);

    //别忘了区别数据库的下划线和实体类的驼峰
    @Update("UPDATE thing set recommend_count = #{recommendCount} where id = #{id}")
    void updateRecommendCount(int recommendCount, String id);

    @Delete("delete from thing where user_id = #{userId}")
    void deleteByUserId(String userId);
}
