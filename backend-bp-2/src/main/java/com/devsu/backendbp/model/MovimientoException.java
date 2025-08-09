package com.devsu.backendbp.model;

public class MovimientoException extends Exception {

	private static final long serialVersionUID = 1L;

	public MovimientoException(String message, Throwable cause) {
		super(message, cause);
	}

	public MovimientoException(String message) {
		super(message);
	}

	public MovimientoException(Throwable cause) {
		super(cause);
	}
}
