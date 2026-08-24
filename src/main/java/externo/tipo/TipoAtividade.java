package externo.tipo;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TipoAtividade {
	EDUCACIONAL("education"),
	RECREACIONAL("recreational"),
	SOCIAL("social"),
	CARIDADE("charity"),
	GASTRONOMICO("cooking"),
	RELAXANTE("relaxation"),
	OCUPANTE("busywork"),
	FACA_VOCE_MESMO("diy"),
    MUSICAL("music");
	
	final private String tipo;
	
	private TipoAtividade(String tipo) {
		this.tipo = tipo;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	@JsonCreator
	public static TipoAtividade getByTipo(String tipo) throws Exception {
		for (TipoAtividade t : values()) {
			if (Objects.equals(t.tipo, tipo)) {
				return t;
			}
		}
		throw new Exception("Tipo não encontrado");
	}
}
