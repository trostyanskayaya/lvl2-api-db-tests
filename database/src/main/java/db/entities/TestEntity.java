package db.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table (name = "test")
@Builder (toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "method_name", nullable = false)
    private String methodName;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    @Column(name = "env", nullable = false)
    private String env;

    @Column(name = "browser")
    private String browser;

    @ManyToOne
    @JoinColumn (name = "status_id")
    private StatusEntity status;

    @ManyToOne
    @JoinColumn (name = "project_id", nullable = false)
    private ProjectEntity project;

    @ManyToOne
    @JoinColumn (name = "session_id", nullable = false)
    private SessionEntity session;

    @ManyToOne
    @JoinColumn (name = "author_id")
    private AuthorEntity author;
}
