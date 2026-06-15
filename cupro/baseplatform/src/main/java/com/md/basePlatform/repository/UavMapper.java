package com.md.basePlatform.repository;

import com.md.basePlatform.domain.Uav;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UavMapper {
    List<Uav> selectList(@Param("keyword") String keyword);
    Uav selectById(@Param("id") Long id);
    int insert(Uav uav);
    int update(Uav uav);
    int deleteById(@Param("id") Long id);
}
