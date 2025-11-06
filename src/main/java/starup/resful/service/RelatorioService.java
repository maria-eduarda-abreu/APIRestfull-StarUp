package starup.resful.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import starup.resful.Empresa;
import starup.resful.repository.EmpresaRepository;
import starup.resful.repository.MetricaAmbientalRepository;
import starup.resful.repository.MetricaSocialRepository;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final EmpresaRepository empresaRepository;
    private final MetricaAmbientalRepository ambientalRepository;
    private final MetricaSocialRepository socialRepository;

    public String gerarRelatorioEsg(Long empresaId, int ano) {


        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada com ID: " + empresaId));
        return String.format(
                "RELATÓRIO ESG SIMULADO PARA: %s (Ano: %d). Implementação da lógica de cálculo pendente.",
                empresa.getNome(),
                ano
        );
    }
}
