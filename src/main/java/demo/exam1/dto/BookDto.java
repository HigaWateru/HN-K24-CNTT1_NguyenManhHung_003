package demo.exam1.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {
    @NotBlank(message = "Tên sách không được để trống")
    @Size(min = 5, max = 150, message = "Độ dài phải từ 5 - 150 kí tự")
    private String title;

    @NotBlank(message = "Tên tác giả không được để trống")
    private String author;

    @NotNull(message = "Ngày xuất bản không được để trống")
    @PastOrPresent(message = "Ngày xuất bản không phải là ngày trong tương lai")
    private LocalDate date;
}
