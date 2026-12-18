
import java.util.Scanner; //Importar el scanner

public class Principal {

	public static void main(String[] args) {
		
		ComponentePC comp1 = new ComponentePC(); //Instanciar primer objeto
		
		Scanner teclado = new Scanner(System.in); //Crear objeto Scanner
		
		//Pedir las características de comp2 al usuario
		System.out.print("Introduce código de referencia: ");
		String codigoReferencia = teclado.nextLine();
		
		System.out.print("Introduce modelo: ");
		String modelo = teclado.nextLine();
		
		System.out.print("Introduce categoría: ");
		String categoria = teclado.nextLine();
		
		System.out.print("Introduce precio base: ");
		String precioBaseStr = teclado.nextLine();
		double precioBase = Double.parseDouble(precioBaseStr); //Convertir String a double
		
		if(precioBase <= 0) { //Si la respuesta no es válida finaliza el programa
			System.out.println("Debe ser un número positivo");
			return;
		}
		
		System.out.print("Introduce stock: ");
		String stockStr = teclado.nextLine();
		int stock = Integer.parseInt(stockStr); //Convertir String a int
		
		if(stock <= 0) { //Si la respuesta no es válida finaliza el programa
			System.out.println("Debe ser un número positivo");
			return;
		}
		
		System.out.print("¿Es reacondicionado (S/N)?: ");
		String respuesta = teclado.nextLine();
		boolean reacondicionado;
		
		//Segun la respuesta se sabra si es reacondicionado
		if(respuesta.equals("S") || respuesta.equals("s")) {
			reacondicionado = true;
		}
		else if(respuesta.equals("N") || respuesta.equals("n")){
			reacondicionado = false;
		}
		else { //Si la respuesta no es válida finaliza el programa
			System.out.println("Respuesta no válida");
			return;
		}
		
		//Instanciar segundo objeto con los datos que ha ingresado el usuario
		ComponentePC comp2 = new ComponentePC(codigoReferencia, modelo, categoria, precioBase, stock, reacondicionado);
		
		//Imprimir en pantalla la ficha de los dos productos
		System.out.println("");
		System.out.println("Ficha productos:");
		System.out.println("Componente 1: " + comp1.toString());
		System.out.println("Componente 2: " + comp2.toString());
		
		//Comprobar con equals que ambos tengan el mismo codigo de referencia
		System.out.println("");
		System.out.println("¿Son ambos el mismo producto en el catálogo?: " + comp1.equals(comp2));
		
		//Pedir al usuario la cantidad deseada
		System.out.println("");
		System.out.print("¿Cuantas unidades desea adquirir?: ");
		String cantidadStr = teclado.nextLine();
		int cantidad = Integer.parseInt(cantidadStr);
		
		//Con la cantidad obtenida procesa la operación
		comp2.procesarVenta(cantidad);

		teclado.close();
	}

}
