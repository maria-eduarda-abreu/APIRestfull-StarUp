package starup.resful.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import starup.resful.MetricaAmbiental;

@Repository
public interface MetricaAmbientalRepository extends JpaRepository<MetricaAmbiental, Long> {
    // Também fica vazio por enquanto.
}
