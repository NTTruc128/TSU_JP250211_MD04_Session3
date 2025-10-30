package ra.edu.session3.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class AnswerDto {

    @NotBlank
    private String content;

    private Boolean isCorrect;
}
