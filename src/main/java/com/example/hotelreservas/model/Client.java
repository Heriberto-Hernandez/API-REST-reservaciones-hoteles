package com.example.hotelreservas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class Client {
    @Id
    private Long idClient;
    @Column(length = 50, nullable = false)
    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;
    @Column(length = 50, nullable = false)
    @NotBlank(message = "El apellido no puede estar vacío")
    private String lastname;
    @Email
    @NonNull
    @NotBlank(message = "El correo no puede estar vacío")
    private String email;
    @Column(length = 50, nullable = false)
    private String phone;
    @FutureOrPresent
    @Column(nullable = false)
    private LocalDate registrationDate;
}
