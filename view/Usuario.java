package br.edu.fatecpg.Forms.view;

public class Usuario {
	private String tema;
	private boolean notificacao;
	private int volume;
	
	public Usuario(String tema, boolean notificacao, int volume) {
		super();
		this.tema = tema;
		this.notificacao = notificacao;
		this.volume = volume;
	}
	public String getTema() {
		return tema;
	}
	public void setTema(String tema) {
		this.tema = tema;
	}
	public boolean isNotificacao() {
		return notificacao;
	}
	public void setNotificacao(boolean notificacao) {
		this.notificacao = notificacao;
	}
	public int getVolume() {
		return volume;
	}
	public void setVolume(int volume) {
		this.volume = volume;
	}
	@Override
	public String toString() {
		return "Usuario [name=" + tema + ", notificacao=" + notificacao + ", volume=" + volume + "]";
	}
	
	
	
	
}
