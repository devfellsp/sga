package br.unitins.topicos1.sga.resource;

import br.unitins.topicos1.sga.model.Regiao;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/regioes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RegiaoResource {

    @GET
    public Response buscarTodos() {

        return Response.ok(Regiao.values()).build();
    }

    @GET
    @Path(  "/{id}")
    public Response buscarPorId(Long id) {
        return Response.ok(Regiao.valueOf(id)).build();
    }

}
