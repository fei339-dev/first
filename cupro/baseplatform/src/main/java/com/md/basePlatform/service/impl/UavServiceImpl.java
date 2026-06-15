package com.md.basePlatform.service.impl;

import com.md.basePlatform.domain.Uav;
import com.md.basePlatform.exception.ServiceException;
import com.md.basePlatform.repository.UavMapper;
import com.md.basePlatform.service.UavService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class UavServiceImpl implements UavService {

    private static final Logger log = LoggerFactory.getLogger(UavServiceImpl.class);
    private final UavMapper uavMapper;

    private static final String[] MODELS = {"CU-100", "CU-200", "CU-300", "CU-400", "CU-500"};
    private static final String[] MANUFACTURERS = {"大疆创新", "道通智能", "极飞科技", "亿航智能", "科比特"};
    private static final String[] STATUSES = {"READY", "MAINTENANCE", "IN_MISSION", "RETIRED"};
    private static final Random RANDOM = new Random();

    public UavServiceImpl(UavMapper uavMapper) {
        this.uavMapper = uavMapper;
    }

    @Override
    public List<Uav> selectList(String keyword) {
        return uavMapper.selectList(keyword);
    }

    @Override
    public Uav selectById(Long id) {
        if (id == null) throw new ServiceException("ID不能为空");
        Uav uav = uavMapper.selectById(id);
        if (uav == null) throw new ServiceException("无人机不存在");
        return uav;
    }

    @Override
    public int insert(Uav uav) {
        uav.setCreateTime(LocalDateTime.now());
        uav.setUpdateTime(LocalDateTime.now());
        if (uav.getStatus() == null) uav.setStatus("READY");
        if (uav.getGpsEnabled() == null) uav.setGpsEnabled(true);
        return uavMapper.insert(uav);
    }

    @Override
    public int update(Uav uav) {
        selectById(uav.getId()); // 检查存在
        uav.setUpdateTime(LocalDateTime.now());
        return uavMapper.update(uav);
    }

    @Override
    public int deleteById(Long id) {
        selectById(id); // 检查存在
        return uavMapper.deleteById(id);
    }

    /**
     * AI 自动生成一架无人机
     */
    public Uav generateRandom() {
        int modelIdx = RANDOM.nextInt(MODELS.length);
        int mfrIdx = RANDOM.nextInt(MANUFACTURERS.length);
        String serialNo = MODELS[modelIdx] + "-" + (1000 + RANDOM.nextInt(9000));

        Uav uav = new Uav();
        uav.setSerialNo(serialNo);
        uav.setModel("Model " + MODELS[modelIdx].substring(3));
        uav.setManufacturer(MANUFACTURERS[mfrIdx]);
        uav.setWeightKg(Math.round((0.5 + RANDOM.nextDouble() * 4.5) * 100.0) / 100.0);
        uav.setMaxSpeedKmh((double) (40 + RANDOM.nextInt(61)));
        uav.setMaxFlightMinutes(15 + RANDOM.nextInt(46));
        uav.setBatteryMah(3000 + RANDOM.nextInt(5001));
        uav.setFirmwareVersion("v" + (1 + RANDOM.nextInt(4)) + "." + RANDOM.nextInt(10) + "." + RANDOM.nextInt(10));
        uav.setCameraSpec(RANDOM.nextBoolean() ? "4K/30fps" : "8K/24fps");
        uav.setGpsEnabled(RANDOM.nextBoolean());
        uav.setPurchaseDate((2024 + RANDOM.nextInt(3)) + "-" +
                String.format("%02d", 1 + RANDOM.nextInt(12)) + "-" +
                String.format("%02d", 1 + RANDOM.nextInt(28)));
        uav.setStatus(STATUSES[RANDOM.nextInt(STATUSES.length)]);
        uav.setRemark(RANDOM.nextBoolean() ? "AI自动生成" : "");

        insert(uav);
        log.info("AI自动生成无人机: {} ({})", uav.getModel(), uav.getSerialNo());
        return uav;
    }
}
