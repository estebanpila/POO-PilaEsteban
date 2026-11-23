package ec.edu.epn.poo.lab6;

// Desafío 1: una tarjeta de regalo (no tiene existencias físicas)
public class ProductoDigital extends Producto {
	private final String codigoCanje;

	public ProductoDigital(String nombre, double precio, String codigoCanje) {
		super(nombre, precio, 0);   // un producto digital no tiene stock
		this.codigoCanje = codigoCanje;
	}

	public String getCodigoCanje() {
		return codigoCanje;
	}
}
