package Actividad3;

import Actividad2.Estudiante;

import java.util.ArrayList;

public class Curso {
    private String nombre;
    private ArrayList<Estudiante> estudiantes;

    public Curso(String nombre){
        this.nombre=nombre;
    }

    public void addEstudiante(Estudiante e){
        if(this.estudiantes==null) this.estudiantes=new ArrayList<>();
        this.estudiantes.add(e);
    }

    @Override
    public String toString() {
//        this.estudiantes.size();
        return "\n" +
                "Curso:'" + nombre + '\n' +
                ", estudiantes:" + estudiantes +
                '}'+"\n";
    }
}
