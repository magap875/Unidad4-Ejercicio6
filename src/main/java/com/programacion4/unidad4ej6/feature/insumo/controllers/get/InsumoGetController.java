package com.programacion4.unidad4ej6.feature.insumo.controllers.get;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;
import com.programacion4.unidad4ej6.config.BaseResponse;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.http.HttpStatus;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoGetController {

    private final IInsumoGetService insumoGetService;

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> getInsumo(
            @PathVariable Long id) {

        long startTime = System.currentTimeMillis();
        InsumoResponseDTO response = insumoGetService.getInsumo(id);
        long duration = System.currentTimeMillis() - startTime;

        System.out.println(
                "Tiempo de respuesta getInsumo: "
                        + duration + " ms");

        return ResponseEntity.status(HttpStatus.OK)
                .header(
                        "X-Response-Time",
                        duration + " ms")
                .body(BaseResponse.ok(
                        response,
                        "Insumo encontrado correctamente"));
    }

    @GetMapping
    public ResponseEntity<List<Insumo>> getAll() {

        long startTime = System.currentTimeMillis();
        List<Insumo> response = insumoGetService.getAll();
        long duration = System.currentTimeMillis() - startTime;

        System.out.println(
                "Tiempo de respuesta getAll: "
                        + duration + " ms");

        return ResponseEntity.ok()
                .header(
                        "X-Response-Time",
                        duration + " ms")
                .body(response);
    }
}