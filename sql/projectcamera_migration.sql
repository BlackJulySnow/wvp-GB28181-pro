-- projectcamera 模块数据库迁移
-- 为 wvp_device_channel 表添加施工监控业务字段

ALTER TABLE wvp_device_channel
    ADD COLUMN permit_num VARCHAR(64) DEFAULT NULL COMMENT '施工许可证号',
    ADD COLUMN handler_name VARCHAR(64) DEFAULT NULL COMMENT '办理人姓名',
    ADD COLUMN handler_phone VARCHAR(20) DEFAULT NULL COMMENT '办理人电话';
