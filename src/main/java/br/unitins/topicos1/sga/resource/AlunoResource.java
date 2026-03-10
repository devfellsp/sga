package br.unitins.topicos1.sga.resource;

import java.util.List;

import br.unitins.topicos1.sga.dto.AlunoDTO;
import br.unitins.topicos1.sga.model.Aluno;
import br.unitins.topicos1.sga.service.AlunoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/alunos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlunoResource {

    @Inject
    AlunoService service;

    @GET
    public List<Aluno> buscarTodos() {
        return service.findAll();
    }

    @GET
    @Path("/find/{nome}")
    public List<Aluno> buscarPorNome(String nome) {
        return service.findByNome(nome);
    }

    @POST
    public Aluno incluir(AlunoDTO dto) {
        return service.create(dto);
    }

    @PUT
    @Path("/{id}")
    public void alterar(Long id, AlunoDTO dto) {
        service.update(id, dto);
    }

    @DELETE
    @Path("/{id}")
    public void apagar(Long id) {
        service.delete(id);
    }
}
