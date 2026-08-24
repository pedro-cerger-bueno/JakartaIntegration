package externo;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import exceptions.ApiException;
import exceptions.ExternalException;
import externo.model.Atividade;
import externo.tipo.TipoAtividade;

//Classe que se conecta a uma api externa de testes
// Utiliza Exception para erros de servidor, Api Exception para BadRequest e External Exception para erros externos
public class ApiExterna {

	
	public static Atividade getAtividade() throws Exception, ExternalException {
		try {
			ObjectMapper mapper = new ObjectMapper();
			HttpRequest getRequest = HttpRequest.newBuilder()
					.uri(new URI("https://bored-api.appbrewery.com/random"))
					.build();
			
			HttpClient httpClient = HttpClient.newHttpClient();
			
			HttpResponse<String> getResponse = 
					httpClient.send(getRequest, BodyHandlers.ofString());
			
			if (getResponse.statusCode() == 200) {
				Atividade atividade = mapper.readValue(getResponse.body(), Atividade.class);
				return atividade;				
			} else {
				throw new ExternalException(getResponse.statusCode(), getResponse.body());
			}
		} catch (URISyntaxException | IOException | InterruptedException e) {
			throw e; // Não faz new Exception para não sobrecarregar as outras exceptions
		}
		
	}
	
	public static List<Atividade> getAtividades(String filtro, Integer participantes) 
			throws ApiException, ExternalException, Exception {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String UrlBase = "https://bored-api.appbrewery.com/filter";
			List<String> parametros = new ArrayList<>();
			
			if (filtro != null) {
				if (TipoAtividade.getByTipo(filtro) == null) {
					throw new ApiException("O tipo de atividade não existe");
				}
				parametros.add("type="+filtro);
			}
			if (participantes != null) {
				Integer[] numValidos = { 1, 2 ,3 , 4, 5 , 6 ,8 };
				if (!Arrays.asList(numValidos).contains(participantes)) {
					throw new ApiException("Numero invalido de participantes");
				}
				parametros.add("participants="+participantes);
			}
			
			if (!parametros.isEmpty()) {
				UrlBase = UrlBase + "?" + String.join("&", parametros);
			}
			HttpRequest httpRequest = HttpRequest.newBuilder()
					.uri(new URI(UrlBase))
					.build();
			
			HttpClient client = HttpClient.newHttpClient();
			HttpResponse<String> response = client.send(httpRequest, BodyHandlers.ofString());
			if (response.statusCode() == 200) {
				List<Atividade> listaAtividades = 
						mapper.readValue(response.body(), new TypeReference<List<Atividade>>(){});
				
				return listaAtividades;				
			} else {
				throw new ExternalException(response.statusCode(), response.body());
			}
		} catch (Exception e) {
			throw e; // Não faz new Exception para não sobrecarregar as outras exceptions
		}
	}
	
	// 3943506
	// 1799120
	// 3141592
	public static Atividade getAtividadePorChave(String chave) throws ApiException, Exception {
		try {
			ObjectMapper mapper = new ObjectMapper();
			if (chave.isBlank()) {
				throw new ApiException("Chave está vazia ou nula");
			}
			HttpRequest req = HttpRequest.newBuilder()
							.uri(new URI("https://bored-api.appbrewery.com/activity/" + chave))
							.build();
			HttpClient client = HttpClient.newHttpClient();
			
			HttpResponse<String> res = client.send(req, BodyHandlers.ofString());
			if (res.statusCode() == 200) {
				return mapper.readValue(res.body(), Atividade.class);				
			} else {
				throw new ExternalException(res.statusCode(), res.body());
			}
		} catch (Exception e){
			throw e; // Não faz new Exception para não sobrecarregar as outras exceptions
		}
	}
}
