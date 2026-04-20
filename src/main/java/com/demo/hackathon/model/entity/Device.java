package com.demo.hackathon.model.entity;

import java.util.Scanner;

public class Device {
    private Long id;
    private String deviceName;
    private String band;
    private Double price;
    private String deviceImage;
    public Device() {
    }

    public Device(Long id, String deviceName, String band, Double price, String deviceImage) {
        this.id = id;
        this.deviceName = deviceName;
        this.band = band;
        this.price = price;
        this.deviceImage = deviceImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBand() {
        return band;
    }

    public void setBand(String band) {
        this.band = band;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(String deviceImage) {
        this.deviceImage = deviceImage;
    }
}
