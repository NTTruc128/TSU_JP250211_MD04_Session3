package ra.edu.session3.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class QuestionDto {

    @NotBlank(message = "Content can not be empty")
    private String content;
}
