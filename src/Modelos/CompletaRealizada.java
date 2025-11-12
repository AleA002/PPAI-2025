package Modelos;

public final class CompletaRealizada extends Estado {


    public CompletaRealizada(String nombreEstado, String ambito) {
        super(nombreEstado, ambito);
    }

    @Override
    public void cerrarOrden(OrdenInspeccion seleccionadaOrden) {
        crearEstado(seleccionadaOrden);
    }


    //public void setFechaHoraCierre(LocalDateTime fechaHoraCierre) {
    //    this.fechaHoraCierre = fechaHoraCierre;
    //}


    public void crearEstado(OrdenInspeccion seleccionadaOrden) {
        Estado estado = new Cerrado("Cerrado", "OrdenInspeccion");
        seleccionadaOrden.setEstado(estado);
    }
}
