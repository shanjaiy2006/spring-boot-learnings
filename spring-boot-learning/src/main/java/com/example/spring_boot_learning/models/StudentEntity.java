
package com.example.spring_boot_learning.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotBlank(message = "Name cannot be empty")
    @Schema(name = "title", description = "This is name field")
    private String name;

    @NotNull
    @NotBlank
    private String rollNo;

    @Pattern(regexp = "male|female|other", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Gender must be male, female or other")
    private String gender;
    private boolean passed;

    @Pattern(regexp = "^[0-9]{10}$") // pattern should be start with ^ and end with $ and 0-9 no's with exactly 10
                                     // digits.
    private String phoneNo;

    @Size(min = 5, max = 20)
    private String description;

}
