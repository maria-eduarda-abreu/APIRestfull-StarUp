package starup.resful.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import starup.resful.Empresa;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    // O JpaRepository já dá:
    // .save()
    // .findById()
    // .findAll()
    // .deleteById()
}