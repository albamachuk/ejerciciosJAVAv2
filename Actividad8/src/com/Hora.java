package com;

public class Hora {

	protected int hora;
	protected int minutos;

	public Hora(int hora, int minuto) {
		this.setHora(hora);
		this.setMinutos(minuto);
	}

	public void inc(int minutos) {
		minutos++;
		if (minutos == 60) {
			minutos = 0;
			hora++;
			if (hora == 24) {
				minutos = 0;
				hora = 0;
			}
		}
	}

	public void setMinutos(int minutos) {
		if (minutos < 00 || minutos > 59) {

		} else {
			this.minutos = minutos;
		}
	}

	public void setHora(int hora) {
		if (hora < 00 || hora > 23) {
		} else {
			this.hora = hora;
		}
	}

	public String toString() {
		return String.format("%02d:%02d", hora, minutos);

	}
}
