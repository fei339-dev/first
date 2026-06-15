-- =============================================
-- SQLite 数据库初始化脚本（匹配参考项目）
-- =============================================

DROP TABLE IF EXISTS uav;

CREATE TABLE IF NOT EXISTS uav (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    serial_no       VARCHAR(100) NOT NULL,
    model           VARCHAR(100) NOT NULL,
    manufacturer    VARCHAR(200) NOT NULL,
    weight_kg       REAL,
    max_speed_kmh   REAL,
    max_flight_minutes INTEGER,
    battery_mah     INTEGER,
    firmware_version VARCHAR(100),
    camera_spec     VARCHAR(200),
    gps_enabled     INTEGER DEFAULT 1,
    purchase_date   VARCHAR(20),
    status          VARCHAR(20) DEFAULT 'READY',
    remark          TEXT,
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 插入示例数据
INSERT INTO uav (serial_no, model, manufacturer, weight_kg, max_speed_kmh, max_flight_minutes, battery_mah, firmware_version, camera_spec, gps_enabled, purchase_date, status, remark)
VALUES ('CU-100', 'DJI Mavic 3 Pro', '大疆创新', 0.9, 75, 43, 5000, 'v2.1.0', '4K/30fps HDR', 1, '2025-06-01', 'READY', '主力航拍机型');

INSERT INTO uav (serial_no, model, manufacturer, weight_kg, max_speed_kmh, max_flight_minutes, battery_mah, firmware_version, camera_spec, gps_enabled, purchase_date, status, remark)
VALUES ('CU-101', 'DJI Phantom 4 RTK', '大疆创新', 1.4, 72, 30, 5870, 'v1.8.5', '4K/60fps', 1, '2025-03-15', 'IN_MISSION', '测绘专用机型');

INSERT INTO uav (serial_no, model, manufacturer, weight_kg, max_speed_kmh, max_flight_minutes, battery_mah, firmware_version, camera_spec, gps_enabled, purchase_date, status, remark)
VALUES ('CU-102', 'Autel EVO II Pro', '道通智能', 1.2, 80, 40, 7100, 'v3.0.2', '6K/30fps', 1, '2025-09-20', 'MAINTENANCE', '抗风能力强，需定期校准');
