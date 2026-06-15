-- =============================================
-- MySQL 数据库初始化脚本
-- =============================================

DROP TABLE IF EXISTS uav;

CREATE TABLE IF NOT EXISTS uav (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL COMMENT '无人机名称',
    model       VARCHAR(100) NOT NULL COMMENT '无人机型号',
    serial_no   VARCHAR(100) NOT NULL UNIQUE COMMENT '无人机编号',
    status      TINYINT DEFAULT 0 COMMENT '状态:0=待飞 1=飞行中 2=返航中 3=已降落 4=维护中',
    status_desc VARCHAR(50) COMMENT '状态描述',
    max_altitude DOUBLE NOT NULL COMMENT '最大飞行高度(米)',
    max_speed   DOUBLE NOT NULL COMMENT '最大飞行速度(km/h)',
    endurance   INT NOT NULL COMMENT '续航时间(分钟)',
    payload     DOUBLE COMMENT '载重能力(kg)',
    manufacturer VARCHAR(200) COMMENT '生产厂商',
    purchase_date VARCHAR(20) COMMENT '购买日期',
    remark      TEXT COMMENT '备注',
    ai_description TEXT COMMENT 'AI生成属性描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='无人机信息表';

-- 插入示例数据
INSERT INTO uav (name, model, serial_no, status, status_desc, max_altitude, max_speed, endurance, payload, manufacturer, purchase_date, remark, ai_description)
VALUES ('大疆御三Pro', 'DJI Mavic 3 Pro', 'DJI-M3P-001', 0, '待飞', 5000, 75, 43, 0.5, '大疆创新', '2025-06-01', '主力航拍机型', '「大疆御三Pro」是一款型号为 DJI Mavic 3 Pro 的无人机。最大飞行高度 5000 米，最大速度 75 km/h，续航时间 43 分钟。有效载重 0.5 kg，适用于航拍、巡检、测绘等多种场景。具备高海拔飞行能力，标准续航配置，适合常规作业。');

INSERT INTO uav (name, model, serial_no, status, status_desc, max_altitude, max_speed, endurance, payload, manufacturer, purchase_date, remark, ai_description)
VALUES ('大疆精灵4RTK', 'DJI Phantom 4 RTK', 'DJI-P4R-002', 3, '已降落', 6000, 72, 30, 0.3, '大疆创新', '2025-03-15', '测绘专用机型', '「大疆精灵4RTK」是一款型号为 DJI Phantom 4 RTK 的无人机。最大飞行高度 6000 米，最大速度 72 km/h，续航时间 30 分钟。有效载重 0.3 kg，适用于航拍、巡检、测绘等多种场景。具备高海拔飞行能力，轻量化设计，快速换电，灵活部署。');

INSERT INTO uav (name, model, serial_no, status, status_desc, max_altitude, max_speed, endurance, payload, manufacturer, purchase_date, remark, ai_description)
VALUES ('道通EVO II Pro', 'Autel EVO II Pro', 'ATL-E2P-003', 1, '飞行中', 7000, 80, 40, 0.4, '道通智能', '2025-09-20', '抗风能力强', '「道通EVO II Pro」是一款型号为 Autel EVO II Pro 的无人机。最大飞行高度 7000 米，最大速度 80 km/h，续航时间 40 分钟。有效载重 0.4 kg，适用于航拍、巡检、测绘等多种场景。具备高海拔飞行能力，标准续航配置，适合常规作业。');
