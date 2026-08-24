package externo.model;

import externo.tipo.TipoAtividade;

public class Atividade {
	private String activity;
	private double availability;
	private TipoAtividade type;
	private int participants;
	private double price;
	private String accessibility;
	private String duration;
	private boolean kidFriendly;
	private String link;
	private String key;
	
	public Atividade() {
	}
	
	public Atividade(String activity, double availability, TipoAtividade type, int participants, double price,
			String accessibility, String duration, boolean kidFriendly, String link, String key) throws Exception {
		this.activity = activity;
		this.availability = availability;
		this.type = type;
		this.participants = participants;
		this.price = price;
		this.accessibility = accessibility;
		this.duration = duration;
		this.kidFriendly = kidFriendly;
		this.link = link;
		this.key = key;
		
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public double getAvailability() {
		return availability;
	}

	public void setAvailability(double availability) {
		this.availability = availability;
	}

	public TipoAtividade getType() {
		return type;
	}

	public void setType(TipoAtividade type) {
		this.type = type;
	}

	public int getParticipants() {
		return participants;
	}

	public void setParticipants(int participants) {
		this.participants = participants;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getAccessibility() {
		return accessibility;
	}

	public void setAccessibility(String accessibility) {
		this.accessibility = accessibility;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public boolean isKidFriendly() {
		return kidFriendly;
	}

	public void setKidFriendly(boolean kidFriendly) {
		this.kidFriendly = kidFriendly;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

}
