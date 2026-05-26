package com.ecolink.api.config;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
//Fejl beskeder hvis der opstår fejl.
public class GlobalExceptionHandler {

	//400: Ikke gyldigt format.
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<?> handleBadFormat(IllegalArgumentException ex) {
		return ResponseEntity.badRequest().body(Map.of(
				"success", false,
				"message", "something whent wrong. Try another format."
			));
	}
	//413: For stor fil.
	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<?> handleTooBigFile(IllegalStateException ex) {
		return ResponseEntity.status(413).body(Map.of(
				"success", false,
				"message", "something whent wrong. The file was too big."
			));	
	}
	//404: Videoen kunne ikke findes.
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> handleVideoWasNotFound(RuntimeException ex) {
		return ResponseEntity.status(404).body(Map.of(
				"success", false,
				"message", "something whent wrong. Video wasn't found."
		));
	}
	//404: Ecopoint blev ikke fudnet.
	@ExceptionHandler(EcopointWasNotFoundException.class)
	public ResponseEntity<?> handlerEcopointWasNotFound(EcopointWasNotFoundException ex){
		return ResponseEntity.status(404).body(Map.of(
				"success", false,
				"message", ex.getMessage()
		));
	}

}
