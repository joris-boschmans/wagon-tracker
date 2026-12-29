package dev.joris;

import static jakarta.ws.rs.core.Response.Status.CREATED;
import static jakarta.ws.rs.core.Response.Status.OK;

import io.quarkus.logging.Log;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/positions")
public class WagonPositionResource {

    private final PositionStore store;

    public WagonPositionResource(PositionStore store) {
        this.store = store;
    }

    @POST
    public Response report(@NotNull @Valid WagonPosition position) {
        Log.infof("Received position report for wagon [%s]", position.wagonId());
        boolean isSaved = store.save(position);
        Log.infof("%s position report for wagon [%s]", isSaved ? "Stored" : "Ignored", position.wagonId());
        return Response.status(isSaved ? CREATED : OK).build();
    }

    @GET
    @Path("/{wagonId}")
    public WagonPosition latest(@PathParam("wagonId") String wagonId) {
        Log.infof("Fetching latest position for wagon [%s]", wagonId);
        return store.findLatest(wagonId)
                .orElseThrow(() -> new NotFoundException("No position found for wagon " + wagonId));
    }

}
