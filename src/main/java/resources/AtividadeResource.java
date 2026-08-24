package resources;

import java.util.List;

import exceptions.ApiException;
import exceptions.ExternalException;
import externo.ApiExterna;
import externo.model.Atividade;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/bored")
public class AtividadeResource {

	@GET
	@Path("/atividades-aleatorias")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAtividades() {
		try {
			Atividade atv = ApiExterna.getAtividade();
			return Response.status(Status.OK).entity(atv).build();
		} 
		catch (ExternalException e) {
			return Response.status(e.getCode()).entity(e.getMessage()).build();
		}
		catch (Exception e) {
			return Response.status(Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
	}

	@GET
	@Path("/atividades")
	@Produces(MediaType.APPLICATION_JSON)

	public Response getAtividades(@QueryParam("atividade") String atividade, 
			@QueryParam("pessoas") Integer pessoas) {
		try {
			List<Atividade> lista = ApiExterna.getAtividades(atividade, pessoas);
			return Response.status(Status.OK).entity(lista).build();
		} 
		catch (ApiException e) {
			return Response.status(Status.BAD_REQUEST).entity(e.getMessage()).build();
		} 
		catch (ExternalException e) {
			return Response.status(e.getCode()).entity(e.getMessage()).build();
		} 
		catch (Exception e) {
			return Response.status(Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
	}

	@GET
	@Path("atividades/{chave}")
	@Produces(MediaType.APPLICATION_JSON)
	public static Response getAtividadePorChave(@PathParam("chave") String chave) {
		try {
			Atividade atividade = ApiExterna.getAtividadePorChave(chave);
			return Response.status(Status.OK).entity(atividade).build();
		} 
		catch (ApiException e) {
			return Response.status(Status.BAD_REQUEST).entity(e.getMessage()).build();
		} 
		catch (ExternalException e) {
			return Response.status(e.getCode()).entity(e.getMessage()).build();
		} 
		catch (Exception e) {
			return Response.status(Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
		}
	}

}
