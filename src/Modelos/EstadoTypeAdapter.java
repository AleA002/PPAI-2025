package Modelos;

import com.google.gson.*;
import java.lang.reflect.Type;

public class EstadoTypeAdapter implements JsonDeserializer<Estado> {

    @Override
    public Estado deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        JsonObject jsonObject = json.getAsJsonObject();
        String nombreEstado = jsonObject.get("nombreEstado").getAsString();

        // según el nombreEstado, devolvemos la subclase correspondiente
        switch (nombreEstado) {
            case "Pendiente":
                return new Pendiente("Pendiente", "OrdenInspeccion");
            case "En progreso":
                return new EnProgreso("En progreso", "OrdenInspeccion");
            case "CompletaRealizada":
                return new CompletaRealizada("CompletaRealizada", "OrdenInspeccion");
            case "Cerrado":
                return new Cerrado("Cerrado", "OrdenInspeccion");
            default:
                throw new JsonParseException("Estado desconocido: " + nombreEstado);
        }
    }
}
