package starup.resful.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import starup.resful.MetricaSocial;

@Repository
public interface MetricaSocialRepository extends JpaRepository<MetricaSocial, Long> {
    // Também fica vazio por enquanto.
}


