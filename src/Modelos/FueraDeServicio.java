package Modelos;



public final class FueraDeServicio extends Estado {


    public FueraDeServicio(String nombreEstado, String ambito) {
        super(nombreEstado, ambito);
    }

    @Override
    public void cerrarOrden(OrdenInspeccion seleccionadaOrden) {

    }

}
