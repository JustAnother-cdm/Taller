package visuales_fx_taller;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Veterinaria vidaAnimal = new Veterinaria("Vida Animal");

        Propietario propietario1 = new Propietario("Carlos Perez", "3101234567", "Calle 123");
        Mascota mascota1 = new Mascota("001", "Firulais", "Perro", "Labrador", 12, propietario1);

        boolean registrada = vidaAnimal.registrarMascota(mascota1);

        if (registrada) {
            JOptionPane.showMessageDialog(null, "Mascota registrada con éxito:\n" + mascota1);
        } else {
            JOptionPane.showMessageDialog(null, "Error: Mascota ya registrada.");
        }

        double costoConsulta = vidaAnimal.calcularCostoConsulta(mascota1);
        JOptionPane.showMessageDialog(null, "El costo de la consulta de " + mascota1.getNombre() + " es: $" + costoConsulta);
    }
}
