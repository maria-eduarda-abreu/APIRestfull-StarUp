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
            @RequestParam int ano) { // Pega o ano da URL
        String relatorioSimulado = relatorioService.gerarRelatorioEsg(empresaId, ano);

        return ResponseEntity.ok(relatorioSimulado);
    }
}