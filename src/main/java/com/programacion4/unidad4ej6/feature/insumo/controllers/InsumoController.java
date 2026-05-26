package com.programacion4.unidad4ej6.feature.insumo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoListService;
import lombok.AllArgsConstructor;

@Controller
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoController {

    private final IInsumoListService insumoService;
    private final IInsumoCreateService insumoCreateService;

    @GetMapping
    public String listarInsumos(Model model) {

        model.addAttribute("insumos", insumoService.listInsumos());

        return "insumos/listado-insumos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {

        model.addAttribute("insumo", new Insumo());

        return "insumos/form-insumo";
    }

    @PostMapping
    public String guardar(@ModelAttribute InsumoCreateDTO insumo) {

        insumoCreateService.createInsumo(insumo);

        return "redirect:/insumos";
    }

}