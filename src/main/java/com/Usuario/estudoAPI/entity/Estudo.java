package com.Usuario.estudoAPI.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "estudos")
public class Estudo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String materia;

    @Column(nullable = false)
    private int minutosEstudados;

    @Column(nullable = false)
    private String data;

    public Estudo() {}

    public Estudo(String materia, int minutosEstudados, String data) {
        this.materia = materia;
        this.minutosEstudados = minutosEstudados;
        this.data = data;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public int getMinutosEstudados() { return minutosEstudados; }
    public void setMinutosEstudados(int minutosEstudados) { this.minutosEstudados = minutosEstudados; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
