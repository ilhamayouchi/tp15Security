package ens.demo;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.Map;

@SpringBootApplication
@RestController
public class Application {
    private final VisitRepository visits;
    private final DataSource database;

    public Application(VisitRepository visits, DataSource database) {
        this.visits = visits;
        this.database = database;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/api/status")
    public Map<String,Object> status() throws SQLException {
        try (var connection = database.getConnection()) {
            return Map.of("database", connection.getMetaData().getDatabaseProductName(),
                          "visits", visits.count());
        }
    }

    @PostMapping("/api/visits")
    public void register() {
        visits.save(new Visit());
    }
}

@Entity
class Visit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}

interface VisitRepository extends JpaRepository<Visit, Long> {}
