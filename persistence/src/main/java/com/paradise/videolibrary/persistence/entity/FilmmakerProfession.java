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
@Table(name = "filmmaker_profession")
public class FilmmakerProfession extends AuditingEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filmmaker_id")
    private Filmmaker filmmaker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profession_id")
    private Profession profession;

    public FilmmakerProfession(Long id, Filmmaker filmmaker, Profession profession) {
        this.id = id;
        this.filmmaker = filmmaker;
        this.profession = profession;

        this.filmmaker.getFilmmakerProfessions().add(this);
        this.profession.getFilmmakerProfessions().add(this);
    }
}
