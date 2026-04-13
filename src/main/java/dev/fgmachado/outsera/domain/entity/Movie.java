package dev.fgmachado.outsera.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name = "release_year")
    private int year;
    private String title;
    @ElementCollection
    @CollectionTable(name = "movie_studios", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "studio")
    private List<String> studios;
    @CollectionTable(name = "movie_producers", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "producer")
    private List<String> producers;
    private boolean winner;
}
