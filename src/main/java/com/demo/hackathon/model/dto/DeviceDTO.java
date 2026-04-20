package com.demo.hackathon.model.dto;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Scanner;

public class DeviceDTO {
    private Long id;
    @NotBlank(message = "Khong duoc de trong")
    @Size(min = 3, max = 100 ,message = "ten phai tu 3-100 ky tu")
    private String deviceName;
    @NotBlank(message = "khong duoc de trong")
    private String band;
    @NotNull(message = "khong duoc de trong")
    @Min(value = 0, message = "gia phai lon hon 0")
    @Max(value = 10000, message = "gia phai nho hon 10000")
    private Double price;
    private MultipartFile imageFile;

    public DeviceDTO() {
    }

    public DeviceDTO(Long id, String deviceName, String band, Double price, MultipartFile imageFile) {
        this.id = id;
        this.deviceName = deviceName;
        this.band = band;
        this.price = price;
        this.imageFile = imageFile;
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

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }
}
