package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.model.PersonaAfectadaDTO;
import io.bootify.safe_ctg.service.PersonaAfectadaService;
import io.bootify.safe_ctg.service.UsuarioService;
import io.bootify.safe_ctg.util.ReferencedException;
import io.bootify.safe_ctg.util.WebUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/personaAfectadas")
public class PersonaAfectadaController {

    private final PersonaAfectadaService personaAfectadaService;
    private final UsuarioService usuarioService;

    public PersonaAfectadaController(final PersonaAfectadaService personaAfectadaService,
                                     final UsuarioService usuarioService) {
        this.personaAfectadaService = personaAfectadaService;
        this.usuarioService = usuarioService;
    }

    @ModelAttribute
    public void prepareContext(final Model model) {
        model.addAttribute("personaRegistradasValues", usuarioService.getUsuarioValues());
    }

    // Página HTML del formulario
    @GetMapping
    public String list(final Model model) {
        model.addAttribute("personaAfectadas", personaAfectadaService.findAll());
        model.addAttribute("personaAfectada", new PersonaAfectadaDTO());
        return "formularios/personaAfectada";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute("personaAfectada") @Valid final PersonaAfectadaDTO personaAfectadaDTO,
            final BindingResult bindingResult,
            final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "formularios/personaAfectada";
        }
        personaAfectadaService.create(personaAfectadaDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS,
                WebUtils.getMessage("personaAfectada.create.success"));
        return "redirect:/personaAfectadas";
    }

    @PostMapping(value = "/add/json", consumes = "application/json")
    public ResponseEntity<String> addJson(@RequestBody @Valid PersonaAfectadaDTO personaAfectadaDTO) {
        personaAfectadaService.create(personaAfectadaDTO);
        return ResponseEntity.ok("✅ Persona afectada registrada correctamente");
    }

    @GetMapping("/list")
    @ResponseBody
    public ResponseEntity<?> listAll() {
        return ResponseEntity.ok(personaAfectadaService.findAll());
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
                         final RedirectAttributes redirectAttributes) {
        try {
            personaAfectadaService.delete(id);
            redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO,
                    WebUtils.getMessage("personaAfectada.delete.success"));
        } catch (final ReferencedException referencedException) {
            redirectAttributes.addFlashAttribute(WebUtils.MSG_ERROR,
                    WebUtils.getMessage(referencedException.getKey(),
                            referencedException.getParams().toArray()));
        }
        return "redirect:/personaAfectadas";
    }
}
