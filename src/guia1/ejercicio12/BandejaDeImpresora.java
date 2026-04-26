package guia1.ejercicio12;

public class BandejaDeImpresora {

    private int cantidadDeHojas;
    private final int BANDEJA_VACIA = 0;
    private final int BANDEJA_LLENA = 35;
    
    public BandejaDeImpresora(int cantidadDeHojas) {
        this.cantidadDeHojas = cantidadDeHojas;
    }

    public int getCantidadDeHojas() {
        return cantidadDeHojas;
    }

    public void recargarBandeja(int cantidadDeHojasParaRecargar) {
        if (cantidadDeHojasParaRecargar <= BANDEJA_LLENA) {
            cantidadDeHojas += cantidadDeHojasParaRecargar;
        } else
            throw new RuntimeException("Cantidad de hojas superior al limite establecido (35 hojas)");
        
    }
    
    public boolean verificarCantidadDeHojas(int cantidadADescontar){
        return (cantidadADescontar < cantidadDeHojas && cantidadDeHojas > BANDEJA_VACIA);
    }
    
    public int nivelSegunCantCaracteres(int cantidadDeCaracteres) {
        int hojas = 0;
        final int CANT_CARACTERES_XHOJA = 20;
       if(cantidadDeHojas > BANDEJA_VACIA){
           hojas = (cantidadDeCaracteres / CANT_CARACTERES_XHOJA);
           
       }
        return hojas;
    }
    
    public void descontarCantidadDeHojas(int cantidad){
     if(cantidadDeHojas > BANDEJA_VACIA && cantidadDeHojas >= cantidad){
         cantidadDeHojas -= cantidad;
     }
     }

    @Override
    public String toString() {
        return "BandejaDeImpresora{" + "cantidadDeHojas=" + cantidadDeHojas + ", BANDEJA_VACIA=" + BANDEJA_VACIA + ", BANDEJA_LLENA=" + BANDEJA_LLENA + '}';
    }
    
    
}