package com.example.demo.models;

public class Devinette {
	private String question;
	private String reponse;
	private String nomImageIndice;
	
	
	public Devinette (String question, String reponse, String nomImageIndice) {
		this.question = question;
		this.reponse = reponse;
		this.nomImageIndice = nomImageIndice;
	}


	public String getQuestion() {
		return question;
	}


	public void setQuestion(String question) {
		this.question = question;
	}


	public String getReponse() {
		return reponse;
	}


	public void setReponse(String reponse) {
		this.reponse = reponse;
	}


	public String getNomImageIndice() {
		return nomImageIndice;
	}


	public void setNomImageIndice(String nomImageIndice) {
		this.nomImageIndice = nomImageIndice;
	}
	
	
}