package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("Museo de Antioquia - Horario: Martes a Sábado de 10:00 AM a 5:30 PM | Domingos de 10:00 AM a 4:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Boleta pagada";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: Ver la colección de Fernando Botero y las obras de artistas antioqueños.");
    }
}
