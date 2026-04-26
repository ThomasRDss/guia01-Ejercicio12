package guia1.ejercicio12;

public class ImpresoraMonocromatica {

    private boolean estaEncendida;
    private CartuchoDeTinta cartucho;
    private BandejaDeImpresora bandeja;

    public ImpresoraMonocromatica() {
        final int cartuchoLleno = 100;
        final int bandejaVacia = 0;
        this.estaEncendida = false;
        this.cartucho = new CartuchoDeTinta(cartuchoLleno);
        this.bandeja = new BandejaDeImpresora(bandejaVacia);
    }

    public void cargarHojas(int cantidad) {
        this.bandeja.recargarBandeja(cantidad);
    }

    public int consultarHojasDisponibles() {
        return this.bandeja.getCantidadDeHojas();
    }

    public void imprimir(Documento documentoAImprimir) {
    int caracteres = documentoAImprimir.getCuerpo().length();
    
    int tintaNecesaria = cartucho.nivelSegunCantCaracteres(caracteres);
    int hojasNecesarias = bandeja.nivelSegunCantCaracteres(caracteres);
    
    if(cartucho.verificarNivelDeTinta(tintaNecesaria) && bandeja.verificarCantidadDeHojas(hojasNecesarias)) {
        
        // 1. Descontamos
        cartucho.descontarNivelDeTinta(tintaNecesaria);
        bandeja.descontarCantidadDeHojas(hojasNecesarias);
        
        // 2. Imprimimos el documento físico
        documentoAImprimir.formatoDocumento();
        
        // 3. MOSTRAR EL GASTO EXACTO DE ESTA TRANSACCIÓN
        System.out.println("\n>>> [DETALLE DEL CONSUMO]");
        System.out.println("- Se gastaron: " + hojasNecesarias + " hojas.");
        System.out.println("- Se consumieron: " + tintaNecesaria + " unidades de tinta.");
        System.out.println("==========================");
        
    } else {
        System.out.println("Error: No hay tinta o papel suficiente para esta impresión.");
    }
}

    public int getTinta() { return this.cartucho.getNivelDeTinta(); }
    public int getHojas() { return this.bandeja.getCantidadDeHojas(); }

    @Override
    public String toString() {
        return "ImpresoraMonocromatica{" + "estaEncendida=" + estaEncendida + ", cartucho=" + cartucho + ", bandeja=" + bandeja + '}';
    }

}
