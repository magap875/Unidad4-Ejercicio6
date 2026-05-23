package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.DolarAPIResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IHistorialPrecioService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HistorialPrecioService implements IHistorialPrecioService {

    private final IInsumoRepository insumoRepository;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://dolarapi.com")
            .build();

    @Override
    public void actualizarPrecios() {

        DolarAPIResponseDTO dolar = webClient
                .get()
                .uri("/v1/dolares/oficial")
                .retrieve()
                .bodyToMono(DolarAPIResponseDTO.class)
                .block();

        Double dolarActual = dolar.getVenta();

        List<Insumo> insumos = insumoRepository.findAll();

        for (Insumo insumo : insumos) {

            if (!insumo.getValorDolarReferencia().equals(dolarActual)) {

                insumo.setValorDolarReferencia(dolarActual);

                Double nuevoPrecioEnPesos = insumo.getPrecioEnDolares() * dolarActual;

                insumo.setPrecioEnPesos(nuevoPrecioEnPesos);

                insumoRepository.save(insumo);
            }
        }

        System.out.println("los precios se actualizaron exitosamente");
    }
}