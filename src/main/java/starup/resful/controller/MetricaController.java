package starup.resful.controller;

// 1. IMPORTS QUE FALTAVAM
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Importa TODOS (RestController, RequestMapping, PostMapping, etc)
import starup.resful.MetricaAmbiental;
import starup.resful.MetricaSocial;
import starup.resful.service.MetricaService;

@RestController
@RequestMapping("/metricas") // Prefixo da URL: /metricas
@RequiredArgsConstructor
public class MetricaController {

    private final MetricaService metricaService; // Injeta o MetricaService

    @PostMapping("/sociais/{empresaId}")
    public ResponseEntity<MetricaSocial> salvarMetricaSocial(
            @PathVariable Long empresaId,
            @RequestBody MetricaSocial metrica) {

        MetricaSocial metricaSalva = metricaService.salvarMetricaSocial(empresaId, metrica);
        return ResponseEntity.status(HttpStatus.CREATED).body(metricaSalva);
    }

    @PostMapping("/ambientais/{empresaId}")
    public ResponseEntity<MetricaAmbiental> salvarMetricaAmbiental(
            @PathVariable Long empresaId,
            @RequestBody MetricaAmbiental metrica) {

        MetricaAmbiental metricaSalva = metricaService.salvarMetricaAmbiental(empresaId, metrica);
        return ResponseEntity.status(HttpStatus.CREATED).body(metricaSalva);
    }
}