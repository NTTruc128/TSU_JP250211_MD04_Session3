package ra.edu.session3.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exam")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class Exam {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO )
    private Long id;

    private String title;

    private String description;
}
