package com.md.basePlatform.service;

import com.md.basePlatform.domain.Uav;
import java.util.List;

public interface UavService {
    List<Uav> selectList(String keyword);
    Uav selectById(Long id);
    int insert(Uav uav);
    int update(Uav uav);
    int deleteById(Long id);
}
