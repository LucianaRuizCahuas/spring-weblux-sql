package ap2._3.luciana.ruiz.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;  // Mejor que Double para precios (evita problemas de precisión)

@Data
@Table("products")  // Nombre de la tabla en PostgreSQL (puedes usar "product" si prefieres singular)
public class Product {

    @Id
    private Integer id;  // Cambia a Integer → coincide con SERIAL en Postgres

    private String name;
    private String description;
    private BigDecimal price;     // ← Recomendado: usa BigDecimal en lugar de Double
    private Integer stock;
    private String brand;
    private String category;
    private String model;
    private String imageUrl;
    private String color;
    private Integer ram;
    private Integer storage;
    private Double screenSize;
    private Boolean active = true;
}