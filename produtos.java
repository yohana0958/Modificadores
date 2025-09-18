package enu.m;

public class produtos {
	    enum Produto {
	        ARROZ, FEIJAO, MACARRAO, LEITE, CAFE, AÇUCAR, SAL, OLEO, FARINHA, CARNE,
	        FRANGO, PEIXE, SABONETE, SHAMPOO, DETERGENTE, DESINFETANTE, PÃO, MANTEIGA,
	        QUEIJO, PRESUNTO, IOGURTE, REFRIGERANTE, SUCO, BISCOITO, CEREAL, MOLHO,
	        TOMATE, CEBOLA, BATATA, BANANA
	    }

	    public static void main(String[] args) {
	        for (Produto p : Produto.values()) {
	            System.out.println("Produto: " + p);
	        }
	    }
	}


