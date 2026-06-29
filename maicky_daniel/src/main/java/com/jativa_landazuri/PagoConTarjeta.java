package com.jativa_landazuri;

public class PagoConTarjeta implements MetodoPago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Cobrando $ " + monto + " a la tarjeta de crédito del miembro.");
        
    }
    
}
