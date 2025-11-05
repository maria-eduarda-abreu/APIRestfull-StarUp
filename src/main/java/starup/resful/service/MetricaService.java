package starup.resful.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import starup.resful.Empresa;
import starup.resful.MetricaAmbiental;
import starup.resful.MetricaSocial;
import starup.resful.repository.EmpresaRepository;
import starup.resful.repository.MetricaAmbientalRepository;
import starup.resful.repository.MetricaSocialRepository;

@Service
@RequiredArgsConstructor
public class MetricaService { // <-- O nome da classe DEVE ser MetricaService

    private final EmpresaRepository empresaRepository;
    private final MetricaAmbientalRepository ambientalRepository;
    private final MetricaSocialRepository socialRepository;

    public MetricaSocial salvarMetricaSocial(Long empresaId, MetricaSocial metrica) {
        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada com ID: " + empresaId));

        metrica.setEmpresa(empresa);
        return socialRepository.save(metrica);
    }

    public MetricaAmbiental salvarMetricaAmbiental(Long empresaId, MetricaAmbiental metrica) {
        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada com ID: " + empresaId));

        metrica.setEmpresa(empresa);
        return ambientalRepository.save(metrica);
    }
}