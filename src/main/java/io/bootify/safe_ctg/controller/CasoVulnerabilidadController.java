package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.model.CasoVulnerabilidadDTO;
import io.bootify.safe_ctg.service.CasoVulnerabilidadService;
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
@RequestMapping("/casoVulnerabilidads")
public class CasoVulnerabilidadController {

    private final CasoVulnerabilidadService casoVulnerabilidadService;
    private final PersonaAfectadaService personaAfectadaService;

    public CasoVulnerabilidadController(final CasoVulnerabilidadService casoVulnerabilidadService,
            final PersonaAfectadaService personaAfectadaService) {
        this.casoVulnerabilidadService = casoVulnerabilidadService;
        this.personaAfectadaService = personaAfectadaService;
    }

    @ModelAttribute
    public void prepareContext(final Model model) {
        model.addAttribute("personaAfectadaValues", personaAfectadaService.getPersonaAfectadaValues());
    }

    @GetMapping
    public String list(final Model model) {
        model.addAttribute("casoVulnerabilidads", casoVulnerabilidadService.findAll());
        return "casoVulnerabilidad/list";
    }

    @GetMapping("/add")
    public String add(
            @ModelAttribute("casoVulnerabilidad") final CasoVulnerabilidadDTO casoVulnerabilidadDTO) {
        return "casoVulnerabilidad/add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute("casoVulnerabilidad") @Valid final CasoVulnerabilidadDTO casoVulnerabilidadDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "casoVulnerabilidad/add";
        }
        casoVulnerabilidadService.create(casoVulnerabilidadDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("casoVulnerabilidad.create.success"));
        return "redirect:/casoVulnerabilidads";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id, final Model model) {
        model.addAttribute("casoVulnerabilidad", casoVulnerabilidadService.get(id));
        return "casoVulnerabilidad/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id,
            @ModelAttribute("casoVulnerabilidad") @Valid final CasoVulnerabilidadDTO casoVulnerabilidadDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "casoVulnerabilidad/edit";
        }
        casoVulnerabilidadService.update(id, casoVulnerabilidadDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("casoVulnerabilidad.update.success"));
        return "redirect:/casoVulnerabilidads";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
            final RedirectAttributes redirectAttributes) {
        casoVulnerabilidadService.delete(id);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO, WebUtils.getMessage("casoVulnerabilidad.delete.success"));
        return "redirect:/casoVulnerabilidads";
    }

}
