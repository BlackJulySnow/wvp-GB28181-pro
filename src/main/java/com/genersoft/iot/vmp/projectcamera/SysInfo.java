package com.genersoft.iot.vmp.projectcamera;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration("sysInfoConfig")
public class SysInfo {
    @Value("${sysInfo.dockingKey}")
    private String dockingKey;
    @Value("${sysInfo.dockingScreet}")
    private String dockingScreet;

    public String getDockingKey() {
        return dockingKey;
    }

    public String getDockingScreet() {
        return dockingScreet;
    }
}
