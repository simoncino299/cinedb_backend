package org.example.cinedatabase.reviews;

import jakarta.persistence.*;
import lombok.*;
import org.example.cinedatabase.movies.Movie;
import org.example.cinedatabase.users.User;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String comment;

    private Integer rating;

    @ManyToOne
    private User user;

    @ManyToOne
    private Movie movie;
}