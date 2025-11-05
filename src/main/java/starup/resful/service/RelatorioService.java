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

        // 1. Busca o nome da empresa
        Empresa empresa = empresaRepository.findById(empresaId)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada com ID: " + empresaId));

        // 2. (LÓGICA PENDENTE)
        // Aqui você deveria:
        // - Chamar o ambientalRepository para buscar todas as métricas de 'ano'
        // - Chamar o socialRepository para buscar todas as métricas de 'ano'
        // - Calcular as médias e indicadores (ex: % mulheres, média de CO2)

        // 3. Retorna o insight simulado
        return String.format(
                "RELATÓRIO ESG SIMULADO PARA: %s (Ano: %d). Implementação da lógica de cálculo pendente.",
                empresa.getNome(),
                ano
        );
    }
}
