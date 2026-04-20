package com.demo.hackathon.repository;

import com.demo.hackathon.model.entity.Device;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
@Repository
public class DeviceRepository {
    private static List<Device> devices = new ArrayList<>();

    public List<Device> findAll() {
        return devices;
    }

    public void save(Device d) {
        if (d.getId() == null) {
            d.setId((long) devices.size()+1);
            devices.add(d);
        } else {
            devices.replaceAll(e -> e.getId().equals(d.getId()) ? d : e);
        }
    }

    public Device findById(Long id) {
        return devices.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(Long id) {
        devices.removeIf(d -> d.getId().equals(id));
    }
}
