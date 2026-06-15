package com.md.basePlatform.domain;

import java.time.LocalDateTime;

/**
 * 无人机实体类（匹配参考项目数据模型）
 */
public class Uav {

    private Long id;
    private String serialNo;          // 编号
    private String model;             // 型号
    private String manufacturer;      // 制造商
    private Double weightKg;          // 重量(kg)
    private Double maxSpeedKmh;       // 最大速度(km/h)
    private Integer maxFlightMinutes; // 续航(分钟)
    private Integer batteryMah;       // 电池容量(mAh)
    private String firmwareVersion;   // 固件版本
    private String cameraSpec;        // 相机规格
    private Boolean gpsEnabled;       // GPS 启用
    private String purchaseDate;      // 采购日期
    private String status;            // READY / MAINTENANCE / IN_MISSION / RETIRED
    private String remark;            // 备注
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSerialNo() { return serialNo; }
    public void setSerialNo(String serialNo) { this.serialNo = serialNo; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }

    public Double getMaxSpeedKmh() { return maxSpeedKmh; }
    public void setMaxSpeedKmh(Double maxSpeedKmh) { this.maxSpeedKmh = maxSpeedKmh; }

    public Integer getMaxFlightMinutes() { return maxFlightMinutes; }
    public void setMaxFlightMinutes(Integer maxFlightMinutes) { this.maxFlightMinutes = maxFlightMinutes; }

    public Integer getBatteryMah() { return batteryMah; }
    public void setBatteryMah(Integer batteryMah) { this.batteryMah = batteryMah; }

    public String getFirmwareVersion() { return firmwareVersion; }
    public void setFirmwareVersion(String firmwareVersion) { this.firmwareVersion = firmwareVersion; }

    public String getCameraSpec() { return cameraSpec; }
    public void setCameraSpec(String cameraSpec) { this.cameraSpec = cameraSpec; }

    public Boolean getGpsEnabled() { return gpsEnabled; }
    public void setGpsEnabled(Boolean gpsEnabled) { this.gpsEnabled = gpsEnabled; }

    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
