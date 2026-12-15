package ec.edu.epn.poo.lab7;

public class PruebaDigital {

	public static void main(String[] args) {
		ProductoDigital tarjeta = new ProductoDigital("Tarjeta", 10.00, "EPN-2026-ABCD");
		System.out.println(tarjeta);
		System.out.println("isAgotado():     " + tarjeta.isAgotado());
		System.out.println("vender(1):       " + tarjeta.vender(1));
//		System.out.println("reponer(1000):   " + tarjeta.reponer(1000));   // una tarjeta no se repone
		System.out.println("vender(1):       " + tarjeta.vender(1));
		System.out.println(tarjeta);
	}
}
