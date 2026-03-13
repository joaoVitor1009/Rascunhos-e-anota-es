package Order;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Client.Client;
import Enum.OrderStatus;

public class Order {

	private LocalDateTime instante;
	private OrderStatus status;
	private Client cliente;
	
	private List<OrderItem> pedidos = new ArrayList<>();

	public Order(LocalDateTime instante, OrderStatus status, Client cliente) {
		this.instante = instante;
		this.status = status;
		this.cliente = cliente;
	}

	public LocalDateTime getInstante() {
		return instante;
	}

	public void setInstante(LocalDateTime instante) {
		this.instante = instante;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public Client getCliente() {
		return cliente;
	}

	public void setCliente(Client cliente) {
		this.cliente = cliente;
	}

	public List<OrderItem> getPedidos() {
		return pedidos;
	}

	
	
	public double total() {
		
	}
	
}
