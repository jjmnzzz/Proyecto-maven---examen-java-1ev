

import java.util.Objects;

public class ComponentePC {

	// Atributos:
	private String codigoReferencia;
	private String modelo;
	private String categoria;
	private double precioBase;
	private int stock;
	private boolean reacondicionado;

	// Constructor predeterminado:
	public ComponentePC() {
		codigoReferencia = "";
		modelo = "";
		categoria = "PLACA";
		precioBase = 0;
		stock = 0;
		reacondicionado = false;
	}

	// Constructor con datos:
	public ComponentePC(String codigoReferencia, String modelo, String categoria, double precioBase, int stock,
			boolean reacondicionado) {
		this.codigoReferencia = codigoReferencia;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precioBase;
		this.stock = stock;
		this.reacondicionado = reacondicionado;
	}

	// Métodos:
	public int calcularMesesGarantia() {

		int mesesGarantia;

		// Según la categoria dada calculara los meses de garantia
		switch (categoria.toUpperCase()) {
		case "CPU":
		case "GPU":
			mesesGarantia = 36;
			break;
		case "RAM":
			mesesGarantia = 60;
			break;
		case "PLACA":
			mesesGarantia = 24;
			break;
		default:
			mesesGarantia = 12;
			break;
		}

		// Si es reacondicionado
		if (reacondicionado) {
			return mesesGarantia / 2;
		}

		return mesesGarantia;

	}

	public double calcularPrecioFinal() {
		// Aplica descuento si es reacondicionado
		if (reacondicionado) {
			precioBase *= 0.8;
		}

		// Comprobaciones con el precio base
		if (precioBase > 500) {
			precioBase *= 0.95;
		} else if (precioBase >= 200 && precioBase <= 500) {
			precioBase *= 0.98;
		} else if (precioBase >= 50 && precioBase <= 199.99) {
			// No sufre variación
		} else {
			precioBase += 5;
		}

		// Devuelve el precio con IVA
		return precioBase *= 1.21;

	}

	public boolean procesarVenta(int cantidad) {
		// Comprueba que cantidad sea negativo
		if (cantidad <= 0) {
			System.out.println("La cantidad debe ser superior a cero");
			return false;
		}
		// Comprueba que cantidad supere el stock
		if (cantidad > stock) {
			System.out.println("No hay unidades suficientes. Unidades en stock: " + stock);
			return false;
		}

		// Resta cantidad a stock y muestra el precio final en pantalla
		stock -= cantidad;
		System.out.println("El precio final es: " + (calcularPrecioFinal() * cantidad));

		// Si el stock es menor a tres lanza un aviso
		if (stock < 3) {
			System.out.println("Aviso: Quedan menos de 3 unidades en stock");
		}

		return true;
	}

	public boolean equals(Object obj) { // Equals compara que el codigo de Referencia sea el mismo
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ComponentePC other = (ComponentePC) obj;
		return Objects.equals(codigoReferencia, other.codigoReferencia);
	}

	public String toString() { // String con todos los datos de la clase
		return "Codigo referencia: " + codigoReferencia + ", modelo: " + modelo + ", categoria: " + categoria
				+ ", precio base: " + precioBase + ", stock: " + stock + ", reacondicionado: " + reacondicionado
				+ ", meses de garantía: " + calcularMesesGarantia() + ", precio final con IVA: "
				+ calcularPrecioFinal();
	}

}
