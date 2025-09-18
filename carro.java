package enu.m;

public class carro {
	enum MarcaCarro {
		TOYOTA, HONDA, FORD, CHEVROLET, BMW, AUDI, VOLKSWAGEN, FIAT, JEEP, MERCEDES
	}

	public static void main(String[] args) {
		for (MarcaCarro marca : MarcaCarro.values()) {
			System.out.println("Marca de carro: " + marca);
		}
	}
}
