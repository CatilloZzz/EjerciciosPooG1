package ni.edu.uam.models;

import lombok.*;

@Getter
@NoArgsConstructor
@Setter
@ToString
@AllArgsConstructor
public class Producto {
    private Long id;
    private  String nombre;
    private String descripcion;
    private Double precioCompra;
    private Double precioVenta;
    private  int cantidad;




}
