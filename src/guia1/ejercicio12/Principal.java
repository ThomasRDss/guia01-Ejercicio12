package guia1.ejercicio12;

import java.time.LocalDate;

public class Principal {

    public static void main(String[] args) {
        ImpresoraMonocromatica impresora = new ImpresoraMonocromatica();

        System.out.println("=== INICIANDO BATERÍA DE PRUEBAS EXHAUSTIVAS ===");
        mostrarEstado(impresora);

        // ---------------------------------------------------------
        // PRUEBA 1: El error humano (Exceso de recarga)
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 1: Sobrecarga de bandeja ---");
        try {
            System.out.println("Intentando meter 50 hojas a la fuerza...");
            impresora.cargarHojas(50); // El límite es 35
        } catch (RuntimeException e) {
            // Capturamos el error elegante que programaste en la bandeja
            System.out.println("¡Error controlado! La bandeja reporta: " + e.getMessage());
        }
        
        // Ahora sí, hacemos una recarga legal y válida al máximo
        System.out.println("Recargando 35 hojas correctamente...");
        impresora.cargarHojas(35);
        mostrarEstado(impresora);

        // ---------------------------------------------------------
        // PRUEBA 2: El camino feliz (Impresión normal)
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 2: Impresión normal ---");
        // Texto de 57 caracteres. 
        // Costo esperado: 3 hojas (57/20 ceil) y 2 de tinta (57/50 ceil).
        Documento docNormal = new Documento(LocalDate.now(), "Contrato", "Este es un contrato estándar con cincuenta y siete letras.");
        impresora.imprimir(docNormal);

        // ---------------------------------------------------------
        // PRUEBA 3: El caso extremo (Documento vacío)
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 3: Documento en blanco ---");
        // Cuerpo de 0 caracteres. Tu lógica debería cobrar 0 tinta y 0 hojas.
        Documento docVacio = new Documento(LocalDate.now(), "Carátula", "");
        impresora.imprimir(docVacio);

        // ---------------------------------------------------------
        // PRUEBA 4: Protección de estado (Documento demasiado masivo)
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 4: Documento masivo (Rechazo) ---");
        // "A".repeat(1000) genera un String de 1000 letras 'A'.
        // Costo esperado: 50 hojas. Pero solo nos quedan 32 en la bandeja.
        Documento docMasivo = new Documento(LocalDate.now(), "Libro", "A".repeat(1000));
        impresora.imprimir(docMasivo); // Debería denegar la impresión y NO descontar nada.
        mostrarEstado(impresora); // Verificamos que los niveles siguen intactos.

        // ---------------------------------------------------------
        // PRUEBA 5: Cálculo matemático al límite (Gastar todo)
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 5: Agotamiento exacto de papel ---");
        // Nos quedan 32 hojas. Queremos gastarlas exactamente.
        // 32 hojas * 20 caracteres por hoja = Podemos imprimir hasta 640 caracteres.
        Documento docLimite = new Documento(LocalDate.now(), "Último Aliento", "X".repeat(635));
        impresora.imprimir(docLimite);
        mostrarEstado(impresora); // Aquí las hojas deberían llegar a EXACTAMENTE 0.

        // ---------------------------------------------------------
        // PRUEBA 6: La negación por tanque vacío
        // ---------------------------------------------------------
        System.out.println("\n--- PRUEBA 6: Imprimir sin recursos ---");
        // Intentamos imprimir el documento normal nuevamente, pero ya no hay hojas.
        impresora.imprimir(docNormal);
        System.out.println("-----------------------------------------");
    }
    
    // Método auxiliar para mantener el main limpio y no repetir tantos System.out.println
    public static void mostrarEstado(ImpresoraMonocromatica imp) {
        System.out.println(">> [ESTADO INTERNO] Tinta: " + imp.getTinta() + " | Hojas: " + imp.getHojas());
    }
}