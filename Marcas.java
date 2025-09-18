package enu.m;

public class Marcas {
	enum MarcaRoupa {
		NIKE, ADIDAS, GUCCI, ZARA, LACOSTE, VANS, PUMA
	}

	public static void main(String[] args) {
		for (MarcaRoupa marca : MarcaRoupa.values()) {
			System.out.println("Marca de roupa: " + marca);
		}
	}
}
