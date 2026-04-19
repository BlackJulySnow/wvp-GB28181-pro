package com.genersoft.iot.vmp.projectcamera;

public class CameraStatus {
    private final String szCameraId;
    private final Integer status;

    public CameraStatus(String szCameraId, Integer status) {
        this.szCameraId = szCameraId;
        this.status = status;
    }

    public String getSzCameraId() {
        return szCameraId;
    }

    public Integer getStatus() {
        return status;
    }
}
