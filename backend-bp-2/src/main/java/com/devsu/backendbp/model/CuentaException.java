package com.devsu.backendbp.model;

public class CuentaException extends Exception {

	private static final long serialVersionUID = 1L;

	public CuentaException(String message, Throwable cause) {
		super(message, cause);
	}

	public CuentaException(String message) {
		super(message);
	}

	public CuentaException(Throwable cause) {
		super(cause);
	}
}
