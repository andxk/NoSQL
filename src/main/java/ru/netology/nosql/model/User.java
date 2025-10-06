package ru.netology.nosql.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String id;

    @NotBlank
    @Size(min = 3, message = "Name must contain at least 3 characters")
    private String name;

    @NotBlank
    @Email(message = "Email is not correct")
    private String email;

    @Min(value = 0, message = "Age cannot be negative")
    private int age;

}
