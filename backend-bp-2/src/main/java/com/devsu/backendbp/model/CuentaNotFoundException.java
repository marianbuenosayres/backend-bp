package com.devsu.backendbp.model;

public class CuentaNotFoundException extends Exception {

	private static final long serialVersionUID = 1L;

	public CuentaNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

	public CuentaNotFoundException(String message) {
		super(message);
	}

	public CuentaNotFoundException(Throwable cause) {
		super(cause);
	}
}
