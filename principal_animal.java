package Modificadores;

public class principal_animal {
	    public static void main(String[] args) {
	        Animal a = new Animal();

	        a.setNome("Leão");
	        a.setCor("Amarelo");
	        a.setTamanho("Grande");
	        a.setPeso("190kg");
	        a.setRaca("Felino");

	        System.out.println("Animal: " + a.getNome());
	        System.out.println("Cor: " + a.getCor());
	        System.out.println("Tamanho: " + a.getTamanho());
	        System.out.println("Peso: " + a.getPeso());
	        System.out.println("Raça: " + a.getRaca());
	    }
	}

