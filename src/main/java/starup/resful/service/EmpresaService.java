package starup.resful.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import starup.resful.Empresa;
import starup.resful.repository.EmpresaRepository;

@Service
@RequiredArgsConstructor
public class EmpresaService { // <-- O nome da classe DEVE ser EmpresaService

    private final EmpresaRepository empresaRepository;

    public Empresa salvarEmpresa(Empresa empresa) {
        return empresaRepository.save(empresa);
    }
}