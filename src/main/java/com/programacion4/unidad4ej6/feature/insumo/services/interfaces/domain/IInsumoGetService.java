package com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain;

import java.util.List;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;

public interface IInsumoGetService {
    
    InsumoResponseDTO getInsumo(Long id);
    List<Insumo> getAll();
}
