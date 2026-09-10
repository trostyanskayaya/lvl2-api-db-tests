package db.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "session")
public class SessionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "session_key", nullable = false)
    private String sessionKey;

    @Column(name = "created_time", nullable = false)
    private LocalDateTime createdTime;

    @Column(name = "build_number", nullable = false)
    private long buildNumber;
}
