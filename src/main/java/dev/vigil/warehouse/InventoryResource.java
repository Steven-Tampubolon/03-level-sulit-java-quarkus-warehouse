package dev.vigil.warehouse;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/inventory")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventoryResource {
    @GET
    public List<InventoryItem> list() {
        return InventoryItem.listAll();
    }

    @POST
    public InventoryItem create(InventoryItem item) {
        item.persist();
        return item;
    }
}
