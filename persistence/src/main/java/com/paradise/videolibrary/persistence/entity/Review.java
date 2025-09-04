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
@Table(name = "review")
@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
public class Review extends AuditingEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(unique = true)
    private String content;

    private Integer grade;

    public Review(Long id, Movie movie, User user, String content, Integer grade) {
        this.id = id;
        this.movie = movie;
        this.user = user;
        this.content = content;
        this.grade = grade;

        this.user.getReviews().add(this);
        this.movie.getReviews().add(this);
    }
}
