package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveCourseDTO {
    private Long id;
    @NotBlank(message="név kötelező")
    private String name;
}
