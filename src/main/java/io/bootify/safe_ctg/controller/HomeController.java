package io.bootify.safe_ctg.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String mostrarHome() {
        return "home/home"; // <-- Este es el login
    }

    @GetMapping("/panel")
    public String mostrarPanel() {
        return "home/index"; // <-- Este es el panel principal
    }

    @GetMapping("/persona-afectada")
    public String personaAfectada() {
        return "formularios/personaAfectada";
    }
    @GetMapping("/incidenteSeguridad")
    public String incidenteSeguridad() {
        return "incidenteSeguridad/add";
    }

    @GetMapping("/casoVulnerabilidad")
    public String casoVulnerabilidad() {
        return "casoVulnerabilidad/add";
    }

    @GetMapping("/solicitudAsistencia")
    public String solicitudAsistencia() {
        return "solicitudAsistencia/add";
    }
}
