package starup.resful.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import starup.resful.service.RelatorioService;

@RestController
@RequestMapping("/relatorios") // Prefixo da URL: /relatorios
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/esg/{empresaId}")
    public ResponseEntity<String> getRelatorioEsg(
            @PathVariable Long empresaId,
            @RequestParam int ano) { // Pega o ano da URL, ex: /relatorios/esg/1?ano=2025

        // Aqui o service faria a busca no banco, os cálculos, e retornaria um DTO
        // Por enquanto, vamos simular a lógica que você implementará no RelatorioService:
        String relatorioSimulado = relatorioService.gerarRelatorioEsg(empresaId, ano);

        return ResponseEntity.ok(relatorioSimulado);
    }
}