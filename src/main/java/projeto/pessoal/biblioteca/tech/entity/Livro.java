package projeto.pessoal.biblioteca.tech.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.NotFound;

import java.util.UUID;

@Entity
@Table(name = "tb_livro")

public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID livroId;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "autor")
    private String autor;

    @Column(name = "anopublicacao")
    private Integer anoPublicacao;

    @Column(name = "categoria")
    private String categoria;

    @Column(name = "qtd")
    @NotFound
    private int quantidade = 0;

}
