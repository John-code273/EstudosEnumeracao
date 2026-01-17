import java.time.LocalDateTime;
import java.util.Scanner;

public class Main{
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Pedido pedido = new Pedido(200, LocalDateTime.now(),OrderStatus.PEDIDO_PENDENTE);

    System.out.println(pedido);
    pedido.setStatus(OrderStatus.valueOf(scanner.nextLine().toUpperCase()));;
    System.out.println(pedido);

    scanner.close();
    }
}
