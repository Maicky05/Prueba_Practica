package com.jativa_landazuri;

public class PagoconTransferencia implements MetodoPago {

    @Override
    public void procesarPago(double monto) {
       System.out.println("Procesando transferencia bancaria por un total de $ " + monto);
        
    }
}
