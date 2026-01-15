package com.nse.neaps.auth.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class JwtDto implements Serializable {

	private static final long serialVersionUID = 3123810910257938262L;
	private String idToken;

	@JsonCreator
	public JwtDto(@JsonProperty("id_token") String idToken) {
		this.idToken = idToken;
	}

	@JsonProperty("id_token")
	public String getIdToken() {
		return idToken;
	}

	public void setIdToken(String idToken) {
		this.idToken = idToken;
	}
}


