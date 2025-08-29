package Actividad2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Estudiante>estudiantes=new ArrayList<>();

        Estudiante estudiante1 = new Estudiante("Juan",20,"Ingenieria en sistemas");
        Estudiante estudiante2 = new Estudiante("Maria",22,"Diseño Gráfico");
        Estudiante estudiante3 = new Estudiante("Medicina",21, "Medicina" );
        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);
        estudiantes.add(estudiante3);
        System.out.println(estudiantes);
    }


}