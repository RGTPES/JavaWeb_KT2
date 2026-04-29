package org.example.javaweb_kt2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên tác phẩm không được để trống")
    @Size(min = 5, max = 150, message = "Tên tác phẩm phải từ 5 đến 150 ký tự")
    private String title;

    @NotBlank(message = "Tên họa sĩ không được để trống")
    private String artist;

    @NotNull(message = "Ngày sáng tác không được để trống")
    @PastOrPresent(message = "Ngày sáng tác không được ở tương lai")
    private LocalDate date;
}