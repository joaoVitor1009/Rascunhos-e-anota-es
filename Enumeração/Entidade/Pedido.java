package Entidade;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import Enum.OrderStatus;

public class Pedido {
	private Integer id;
	private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	private LocalDateTime data;
	private OrderStatus status;
	
	public Pedido() {}

	public Pedido(Integer id, LocalDateTime data, OrderStatus status) {
		this.id = id;
		this.data = data;
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		
		return "Pedido [id=" + id + ", data=" + data.format(fmt) + ", status=" + status + "]";
	}
	
	
	
	
	
	
	
}
