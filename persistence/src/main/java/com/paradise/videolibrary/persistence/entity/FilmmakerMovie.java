package com.paradise.videolibrary.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;
import org.hibernate.envers.RelationTargetAuditMode;

@EqualsAndHashCode(callSuper = false)
@Data
@NoArgsConstructor
@Builder
@Entity
@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
@Table(name = "filmmaker_movie")
public class FilmmakerMovie extends AuditingEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filmmaker_id")
    private Filmmaker filmmaker;

    public FilmmakerMovie(Long id, Movie movie, Filmmaker filmmaker) {
        this.id = id;
        this.movie = movie;
        this.filmmaker = filmmaker;

        this.movie.getFilmmakerMovie().add(this);
        this.filmmaker.getFilmmakerMovie().add(this);
    }
}
