package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.model.IncidenteSeguridadDTO;
import io.bootify.safe_ctg.service.IncidenteSeguridadService;
import io.bootify.safe_ctg.service.PersonaAfectadaService;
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
@RequestMapping("/incidenteSeguridads")
public class IncidenteSeguridadController {

    private final IncidenteSeguridadService incidenteSeguridadService;
    private final PersonaAfectadaService personaAfectadaService;

    public IncidenteSeguridadController(final IncidenteSeguridadService incidenteSeguridadService,
            final PersonaAfectadaService personaAfectadaService) {
        this.incidenteSeguridadService = incidenteSeguridadService;
        this.personaAfectadaService = personaAfectadaService;
    }

    @ModelAttribute
    public void prepareContext(final Model model) {
        model.addAttribute("personaAfectadasValues", personaAfectadaService.getPersonaAfectadaValues());
    }

    @GetMapping
    public String list(final Model model) {
        model.addAttribute("incidenteSeguridads", incidenteSeguridadService.findAll());
        return "incidenteSeguridad/list";
    }

    @GetMapping("/add")
    public String add(
            @ModelAttribute("incidenteSeguridad") final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        return "incidenteSeguridad/add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute("incidenteSeguridad") @Valid final IncidenteSeguridadDTO incidenteSeguridadDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "incidenteSeguridad/add";
        }
        incidenteSeguridadService.create(incidenteSeguridadDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("incidenteSeguridad.create.success"));
        return "redirect:/incidenteSeguridads";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id, final Model model) {
        model.addAttribute("incidenteSeguridad", incidenteSeguridadService.get(id));
        return "incidenteSeguridad/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id,
            @ModelAttribute("incidenteSeguridad") @Valid final IncidenteSeguridadDTO incidenteSeguridadDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "incidenteSeguridad/edit";
        }
        incidenteSeguridadService.update(id, incidenteSeguridadDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("incidenteSeguridad.update.success"));
        return "redirect:/incidenteSeguridads";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
            final RedirectAttributes redirectAttributes) {
        incidenteSeguridadService.delete(id);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO, WebUtils.getMessage("incidenteSeguridad.delete.success"));
        return "redirect:/incidenteSeguridads";
    }

}
