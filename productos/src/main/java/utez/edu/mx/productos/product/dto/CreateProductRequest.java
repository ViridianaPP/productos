package utez.edu.mx.productos.product.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

import utez.edu.mx.productos.product.model.UnitOfMeasure;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProductRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80, message = "El nombre no debe exceder 80 caracteres")
    @Pattern(regexp = "^[\\p{L}\\p{M}0-9 .-]+$", message = "El nombre solo permite letras, acentos, números, guiones medios y puntos")
    private String name;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    @Digits(integer = 8, fraction = 2, message = "El precio debe tener máximo 8 enteros y 2 decimales")
    private BigDecimal price;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 255, message = "La descripción no debe exceder 255 caracteres")
    @Pattern(regexp = "^[\\p{L}\\p{M}0-9 .-]+$", message = "La descripción solo permite letras, acentos, números, guiones medios y puntos")
    private String description;

    @NotNull(message = "La unidad de medida es obligatoria")
    private UnitOfMeasure unitOfMeasure;

    @NotNull(message = "El contenido es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El contenido debe ser mayor a 0")
    @Digits(integer = 7, fraction = 3, message = "El contenido debe tener máximo 7 enteros y 3 decimales")
    private BigDecimal content;
}
