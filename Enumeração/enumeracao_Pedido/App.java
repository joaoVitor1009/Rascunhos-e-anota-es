package enumeracao_Pedido;

import java.time.LocalDateTime;

import Entidade.Pedido;
import Enum.OrderStatus;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pedido pedido = new Pedido(1, LocalDateTime.now(), OrderStatus.Pagamento_Pendente );
		
		System.out.println(pedido);
		
		OrderStatus status = OrderStatus.valueOf("Entregue"); // converter String em tipo enum
		
		System.out.println(status);
		}

}
