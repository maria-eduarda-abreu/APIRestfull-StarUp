package starup.resful;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "METRICAS_AMBIENTAIS")
@Data
public class MetricaAmbiental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer mes;
    private Integer ano;
    private Double consumoKwh;
    private Double emissaoCo2Ton;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;
    // ... (getters/setters ou @Data)
}
