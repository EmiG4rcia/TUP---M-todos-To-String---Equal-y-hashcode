package Actividad3;

import java.util.ArrayList;
import java.util.List;
import Actividad2.Estudiante;

public class main {
    public static void main(String[] args) {
        List<Curso>cursos= new ArrayList<>();

        Curso curso1 = new Curso("Matematicas");
        Curso curso2 = new Curso("Geografia");
        Curso curso3 = new Curso("Historia");

        curso1.addEstudiante(new Estudiante("Juan",20,"Ingenieria en sistemas"));
        curso2.addEstudiante(new Estudiante("Maria",22,"Diseño Gráfico"));
        curso3.addEstudiante(new Estudiante("Medicina",21, "Medicina" ));

        cursos.add(curso1);
        cursos.add(curso2);
        cursos.add(curso3);

        System.out.println(cursos);
    }

}
