package com.bitrot.act1_t4.apilocal.controller;

import com.bitrot.act1_t4.apilocal.MetricasServidor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ServidorController {
    @GetMapping("/status")
    public MetricasServidor getStatusServidor() {
        return new MetricasServidor (50, 70, 80, true);
    }
}

