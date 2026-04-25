package gonzalez.yair.controlcontenedores;

import java.time.LocalDate;

public class Alimento {

    private String nombre;
    private LocalDate fechaCaducidad;

    public Alimento (String nombre, LocalDate fechaCaducidad){
        this.nombre = nombre;
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String toString() {
        return "Alimento: " + nombre + " Fecha de caducidad: " + fechaCaducidad;
    }
}
