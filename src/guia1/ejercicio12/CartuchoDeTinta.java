package guia1.ejercicio12;

public class CartuchoDeTinta {

    private int nivelDeTinta;
    private final int CARTUCHO_VACIO = 0;
    private final int CARTUCHO_LLENO = 100;
    
    public CartuchoDeTinta(int nivelDeTinta) {
        this.nivelDeTinta = nivelDeTinta;
    }

    public int getNivelDeTinta() {
        return nivelDeTinta;
    }
    
    public boolean verificarNivelDeTinta(int cantidadADescontar){
        return (cantidadADescontar < nivelDeTinta && nivelDeTinta > CARTUCHO_VACIO);
    }
    
    public int nivelSegunCantCaracteres(int cantidadDeCaracteres) {
        int cantidadDeTinta = 0;
        final int CANT_REDUCIR_TINTA = 50;
       if(cantidadDeCaracteres > 0){
           cantidadDeTinta = cantidadDeCaracteres / CANT_REDUCIR_TINTA ;
       }
        return cantidadDeTinta;
    }
    
    public void descontarNivelDeTinta(int cantidad){
        if(nivelDeTinta > CARTUCHO_VACIO && nivelDeTinta > cantidad){
            nivelDeTinta -= cantidad;
        }
    }

    @Override
    public String toString() {
        return "CartuchoDeTinta{" + "nivelDeTinta=" + nivelDeTinta + ", CARTUCHO_VACIO=" + CARTUCHO_VACIO + ", CARTUCHO_LLENO=" + CARTUCHO_LLENO + '}';
    }
    
    
}