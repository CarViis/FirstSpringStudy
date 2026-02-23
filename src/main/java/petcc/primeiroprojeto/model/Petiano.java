package petcc.primeiroprojeto.model;

import jakarta.persistence.*;

@Entity
@Table (name="petianos")
public class Petiano {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "curso", nullable = false)
    private String curso;

    @Column(name = "imagem", nullable = true)
    private String imagem;

    public Petiano(){}

    public Petiano(String nome, String curso, String imagem){
        this.curso = curso;
        this.nome = nome;
        this.imagem = imagem;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
    public String getImagem() {
        return imagem;
    }
}
