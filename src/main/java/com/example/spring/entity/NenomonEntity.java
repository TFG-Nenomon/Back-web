package com.example.spring.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "nenomon")
public class NenomonEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_nenomon")
    private Long id;

    @Column(name = "nombre")
    private String name;

    @Column(name = "tipo")
    private String tipo;

    @Column(name = "hp")
    private Integer hp;

    @Column(name = "ataque")
    private Integer atk;

    @Column(name = "defensa")
    private Integer def;

    @Column(name = "nivel")
    private Integer level;

    @JsonIgnore
    @OneToMany(mappedBy = "nenomon")
    private List<UsuarioNenomonEntity> nenomons;


}
