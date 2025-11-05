package starup.resful.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import starup.resful.Empresa;
import starup.resful.service.EmpresaService;

@RestController
@RequestMapping("/empresas") // Define o prefixo da URL para todos os métodos deste controller
@RequiredArgsConstructor // (Lombok) Cria um construtor com os 'final'
public class EmpresaController {

    private final EmpresaService empresaService; // Injeta o Service

    @PostMapping
    public ResponseEntity<Empresa> cadastrarEmpresa(@RequestBody Empresa empresa) {
        // Delega a lógica de salvar para o service
        Empresa novaEmpresa = empresaService.salvarEmpresa(empresa);
        // Retorna 201 Created com a nova empresa no corpo da resposta
        return ResponseEntity.status(HttpStatus.CREATED).body(novaEmpresa);
    }

    // Você pode adicionar outros endpoints aqui depois, como:
    // @GetMapping("/{id}")
    // public ResponseEntity<Empresa> buscarEmpresa(@PathVariable Long id) { ... }
}
