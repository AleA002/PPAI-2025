package Modelos;



public final class Incompleto extends Estado {


    public Incompleto(String nombreEstado, String ambito) {
        super(nombreEstado, ambito);
    }

    @Override
    public void cerrarOrden(OrdenInspeccion seleccionadaOrden) {

    }

}
