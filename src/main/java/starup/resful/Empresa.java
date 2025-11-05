package starup.resful;

// IMPORTS QUE FALTAM
import jakarta.persistence.*;
import lombok.Data;

@Entity // <-- Isso não deve mais estar vermelho
@Table(name = "EMPRESAS")
@Data // <-- Isso também
public class Empresa {

    @Id // <-- E assim por diante
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String cnpj;
}
