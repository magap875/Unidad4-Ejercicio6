package com.programacion4.unidad4ej6.feature.insumo.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.WebClient;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.DolarAPIResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.impl.domain.HistorialPrecioService;

import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class HistorialPrecioServiceTest {

        @Mock
        private IInsumoRepository insumoRepository;

        @Mock
        private WebClient webClient;

        @Mock
        private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

        @Mock
        private WebClient.RequestHeadersSpec requestHeadersSpec;

        @Mock
        private WebClient.ResponseSpec responseSpec;

        @InjectMocks
        private HistorialPrecioService historialPrecioService;

        @BeforeEach
        void setup() {

                ReflectionTestUtils.setField(
                                historialPrecioService,
                                "webClient",
                                webClient);
        }

        @Test
        void deberiaActualizarValorDolarReferencia() {

                Insumo insumo = new Insumo();

                insumo.setPrecioEnDolares(10.0);
                insumo.setValorDolarReferencia(1000.0);
                insumo.setPrecioEnPesos(10000.0);

                DolarAPIResponseDTO response = new DolarAPIResponseDTO();

                response.setVenta(1200.0);

                mockApi(response);

                when(insumoRepository.findAll())
                                .thenReturn(List.of(insumo));

                historialPrecioService.actualizarPrecios();

                assertEquals(1200.0, insumo.getValorDolarReferencia());
        }

        @Test
        void deberiaActualizarPrecioEnPesos() {

                Insumo insumo = new Insumo();

                insumo.setPrecioEnDolares(10.0);
                insumo.setValorDolarReferencia(1000.0);
                insumo.setPrecioEnPesos(10000.0);

                DolarAPIResponseDTO response = new DolarAPIResponseDTO();

                response.setVenta(1200.0);

                mockApi(response);

                when(insumoRepository.findAll())
                                .thenReturn(List.of(insumo));

                historialPrecioService.actualizarPrecios();

                assertEquals(12000.0, insumo.getPrecioEnPesos());
        }

        @Test
        void noDeberiaActualizarSiElDolarNoCambio() {

                Insumo insumo = new Insumo();

                insumo.setPrecioEnDolares(10.0);
                insumo.setValorDolarReferencia(1200.0);
                insumo.setPrecioEnPesos(12000.0);

                DolarAPIResponseDTO response = new DolarAPIResponseDTO();

                response.setVenta(1200.0);

                mockApi(response);

                when(insumoRepository.findAll())
                                .thenReturn(List.of(insumo));

                historialPrecioService.actualizarPrecios();

                verify(insumoRepository, never()).save(any());
        }

        private void mockApi(DolarAPIResponseDTO response) {

                when(webClient.get())
                                .thenReturn(requestHeadersUriSpec);

                when(requestHeadersUriSpec.uri("/v1/dolares/oficial"))
                                .thenReturn(requestHeadersSpec);

                when(requestHeadersSpec.retrieve())
                                .thenReturn(responseSpec);

                when(responseSpec.bodyToMono(DolarAPIResponseDTO.class))
                                .thenReturn(Mono.just(response));
        }
}