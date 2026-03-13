package ConversorDollar;

public class ConversorDollar {
public static double price;
public static final double IOF = 6;

public static void Dollar(double d) {
	price = price * d; 
}
public static double resultado() {
	return price + price*IOF/100;
}
}
