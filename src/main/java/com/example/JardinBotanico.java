package com.example;

public class JardinBotanico  implements EspacioCultural{
    @Override
    public void mostrarHorario(){
        System.out.println("Lugar: Jardín Botánico\r\n" + "Horario: 9:00 AM - 4:30 PM"  //
                        );
    }

    @Override
    public String obtenerRequisitoEntrada(){
        return "Requisito: Entrada libre (algunos eventos requieren registro)";

    }

    @Override
    public void realizarActividadPrincipal(){
        System.out.println("Actividad: Caminando por el Bosque Tropical...\n" + 
                        "----------------------------\r\n" + //
                        "");

    }
}
