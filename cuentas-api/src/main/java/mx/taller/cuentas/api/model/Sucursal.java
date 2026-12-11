//EXAMEN ELIZABETH ARRIAGA RAMIREZ 
//11 DE DIC 2026
package mx.taller.cuentas.api.model;

// Imports de Lombok
import lombok.Getter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// Imports para trabajar con la base de datos
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;


@Getter
@Entity
// Creo de una vez mi tabla de sucursales
@Table(name = "sucursales")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Regla de negocio de clave no repetida
    @Column(unique = true)
    private String clave;

    private String nombre;
    private String ciudad;

    // Constructor para crear una nueva sucursal
    public Sucursal(String clave, String nombre, String ciudad) {
        this.clave = clave;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Actualiza los datos de la sucursal sin modificar su clave
    public void actualizar(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }
}