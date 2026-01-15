package com.nse.neaps.auth.dto;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AuthenticationResponse implements Serializable{

	private static final long serialVersionUID = 5656174699687539383L;

	private String token;
	private String status;
	private String errorCode;

}
