package com.bitrot.act1_t4.apilocal.controller;

import com.bitrot.act1_t4.apilocal.MetricasServidor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProyectoController {
    @GetMapping("/info")
    public String getInfo() {
        return "CBMR";
    }

    @GetMapping("/datos-personales")
    public List<String> getDatosPersonales() {
        return List.of("Nombre: Mauricio Raciel", "Edad: 21", "Correo: 23160876@itoaxaca.edu.mx");
    }
}
