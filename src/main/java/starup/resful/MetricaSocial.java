package starup.resful;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "METRICAS_SOCIAIS")
@Data
public class MetricaSocial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer mes;
    private Integer ano;
    private Integer totalFuncionarios;
    private Integer mulheresLideranca;
    private Integer funcionariosPcd;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;
    // ... (getters/setters ou @Data)
}