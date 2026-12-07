package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveStudentDTO {
    private Long id;
    @NotBlank(message="név kötelező")
    private String name;
    @NotBlank(message="email kötelező")
    @Email(message="email formátum kell")
    private String email;
}
