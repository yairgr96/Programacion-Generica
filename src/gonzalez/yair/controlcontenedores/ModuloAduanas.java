package gonzalez.yair.controlcontenedores;

import java.time.LocalDate;
import java.util.ArrayList;

public class ModuloAduanas {
    public static void main(String[] args) {

        // Inicialización de listas dinámicas para almacenar objetos
        ArrayList<Vehiculo> vehiculos  = new ArrayList<>();
        ArrayList<Alimento> alimentos = new ArrayList<>();

        // Registro y carga de datos iniciales de vehículos
        vehiculos.add(new Vehiculo("Volkwagen", "Jetta"));
        vehiculos.add(new Vehiculo("Kia", "Forte"));
        vehiculos.add(new Vehiculo("Kia", "Rio"));

        // Registro de alimentos con fechas de caducidad específicas
        alimentos.add(new Alimento("Frijoles", LocalDate.of(2027, 12, 19)));
        alimentos.add(new Alimento("Arroz", LocalDate.now()));

        // Despliegue de la lista de vehículos en consola
        for (Vehiculo vehiculo : vehiculos){
            System.out.println(vehiculo);
        }
        System.out.println("Vehiculos al momento " + vehiculos.size());

        // Sección visual para el reporte de alimentos
        System.out.println("**** Alimentos****");
        for (Alimento a: alimentos){
            System.out.println(a);
        }
        System.out.println("********");

        // Eliminación de un registro (índice 2: Kia Rio) y actualización de la lista
        vehiculos.remove(2);

        // Mostrar lista actualizada de vehículos tras la eliminación
        for (Vehiculo v: vehiculos){
            System.out.println(v);
        }
        System.out.println("Total vehiculos " + vehiculos.size());



    }
}
