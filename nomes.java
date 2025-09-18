package enu.m;

public class nomes {
	enum NomePessoa {
		ANA, BRUNO, CARLA, DANIEL, EDUARDO, FERNANDA, GABRIEL, HELENA, IGOR, JULIA, KAREN, LUCAS, MARIA, NATHALIA,
		OTAVIO, PAULA, RAFAEL, SANDRA, THIAGO, VITOR
	}

	public static void main(String[] args) {
		for (NomePessoa nome : NomePessoa.values()) {
			System.out.println("Nome: " + nome);
		}
	}
}
