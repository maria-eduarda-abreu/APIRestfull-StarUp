package starup.resful;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "EMPRESAS")
@Data
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String cnpj;
}
