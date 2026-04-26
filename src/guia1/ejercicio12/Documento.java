package guia1.ejercicio12;

import java.time.LocalDate;

public class Documento {

    private LocalDate fecha;
    private String titulo;
    private String cuerpo;

    public Documento(LocalDate fecha, String titulo, String cuerpo) {
        this.fecha = fecha;
        this.titulo = titulo;
        this.cuerpo = cuerpo;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public void formatoDocumento(){
        System.out.println(fecha + "    " + titulo);
        System.out.println(cuerpo);
    }
}