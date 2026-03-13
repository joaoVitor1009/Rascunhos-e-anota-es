package entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContratoH {
private LocalDate data;
private double valorH;
private double hora;
private static int idCont = 1;
private int id;


public ContratoH() {
}


public ContratoH(LocalDate data, double valorH, double hora) {
	this.data = data;
	this.valorH = valorH;
	this.id = idCont++;
	this.hora = hora;
}


public LocalDate getData() {
	return data;
}


public void setData(LocalDate data) {
	this.data = data;
}


public double getValorH() {
	return valorH;
}


public void setValorH(double valorH) {
	this.valorH = valorH;
}


public double getHora() {
	return hora;
}


public void setHora(double hora) {
	this.hora = hora;
}



public int getId() {
	return id;
}




public void setId(int id) {
	this.id = id;
}


public double Total() {
	return valorH*hora;
}


@Override
public String toString() {
	return "ContratoH [data= " + data + ", valorH= " + valorH + ", hora= " + hora + ", id= " + id + "]";
}



}
