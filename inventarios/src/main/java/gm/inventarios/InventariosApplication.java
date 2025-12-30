package gm.inventarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import gm.inventarios.modelo.Producto;

@SpringBootApplication
public class InventariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventariosApplication.class, args);
		//pueba de lonbok
		Producto producto=new Producto();
		//producto.setDescripcion("Camisa M");
		//producto.setPrecio(600.0);
		//producto.setExistencia(30);
		// imprimir el objeto se llama tostring de lombok
		System.out.println(producto);
	}

}
