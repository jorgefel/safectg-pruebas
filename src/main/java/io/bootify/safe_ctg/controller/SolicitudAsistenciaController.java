package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.model.SolicitudAsistenciaDTO;
import io.bootify.safe_ctg.service.PersonaAfectadaService;
import io.bootify.safe_ctg.service.SolicitudAsistenciaService;
import io.bootify.safe_ctg.util.WebUtils;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/solicitudAsistencias")
public class SolicitudAsistenciaController {

    private final SolicitudAsistenciaService solicitudAsistenciaService;
    private final PersonaAfectadaService personaAfectadaService;

    public SolicitudAsistenciaController(
            final SolicitudAsistenciaService solicitudAsistenciaService,
            final PersonaAfectadaService personaAfectadaService) {
        this.solicitudAsistenciaService = solicitudAsistenciaService;
        this.personaAfectadaService = personaAfectadaService;
    }

    @ModelAttribute
    public void prepareContext(final Model model) {
        model.addAttribute("personaAfectadaValues", personaAfectadaService.getPersonaAfectadaValues());
    }

    @GetMapping
    public String list(final Model model) {
        model.addAttribute("solicitudAsistencias", solicitudAsistenciaService.findAll());
        return "solicitudAsistencia/list";
    }

    @GetMapping("/add")
    public String add(
            @ModelAttribute("solicitudAsistencia") final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        return "solicitudAsistencia/add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute("solicitudAsistencia") @Valid final SolicitudAsistenciaDTO solicitudAsistenciaDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "solicitudAsistencia/add";
        }
        solicitudAsistenciaService.create(solicitudAsistenciaDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("solicitudAsistencia.create.success"));
        return "redirect:/solicitudAsistencias";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id, final Model model) {
        model.addAttribute("solicitudAsistencia", solicitudAsistenciaService.get(id));
        return "solicitudAsistencia/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id,
            @ModelAttribute("solicitudAsistencia") @Valid final SolicitudAsistenciaDTO solicitudAsistenciaDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "solicitudAsistencia/edit";
        }
        solicitudAsistenciaService.update(id, solicitudAsistenciaDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("solicitudAsistencia.update.success"));
        return "redirect:/solicitudAsistencias";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
            final RedirectAttributes redirectAttributes) {
        solicitudAsistenciaService.delete(id);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO, WebUtils.getMessage("solicitudAsistencia.delete.success"));
        return "redirect:/solicitudAsistencias";
    }

}
