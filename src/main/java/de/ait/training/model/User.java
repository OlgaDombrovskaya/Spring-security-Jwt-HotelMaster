package de.ait.training.model;
import de.ait.training.enums.RoleStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@NoArgsConstructor
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private RoleStatus role;

    public User(String username, String password, RoleStatus role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
