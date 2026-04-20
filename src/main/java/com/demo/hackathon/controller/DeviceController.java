package com.demo.hackathon.controller;

import com.demo.hackathon.model.dto.DeviceDTO;
import com.demo.hackathon.model.entity.Device;
import com.demo.hackathon.repository.DeviceRepository;
import com.demo.hackathon.service.UploadFile;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/devices")
public class DeviceController {
    @Autowired
    private DeviceRepository repo;
    @Autowired
    private UploadFile uploadService;

    @GetMapping
    public String list(Model model){
        model.addAttribute("devices",repo.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("devicesDTO",new DeviceDTO());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("devicesDTO") DeviceDTO dto,BindingResult result){
        if (result.hasErrors()){
            return "form";
        }
        Device entity = new Device();
        entity.setId(dto.getId());
        entity.setDeviceName(dto.getDeviceName());
        entity.setBand(dto.getBand());
        entity.setPrice(dto.getPrice());
        String fileName = uploadService.uploadToLocal(dto.getImageFile());
        if (!fileName.isEmpty()) {
            entity.setDeviceImage(fileName);
        } else if (dto.getId() != null) {
            entity.setDeviceImage(repo.findById(dto.getId()).getDeviceImage());
        }
        repo.save(entity);
        return "redirect:/devices";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Device d = repo.findById(id);
        DeviceDTO dto = new DeviceDTO(d.getId(), d.getDeviceName(),d.getBand(),d.getPrice(),null);
        model.addAttribute("devicesDTO", dto);
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        repo.delete(id);
        return "redirect:/devices";
    }
}

