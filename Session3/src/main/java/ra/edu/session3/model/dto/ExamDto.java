package ra.edu.session3.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class ExamDto {
    @NotBlank
    private String title;

    @NotBlank
    private String description;
}
