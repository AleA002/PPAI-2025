package Modelos;



public final class Operativo extends Estado {


    public Operativo(String nombreEstado, String ambito) {
        super(nombreEstado, ambito);
    }

    @Override
    public void cerrarOrden(OrdenInspeccion seleccionadaOrden) {

    }

}
