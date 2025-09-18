package Modificadores;

public class Endereço {
		private String rua;
		private int numero;
		private String bairro;
		private String cep;
		private Cidade cidade;

		public Endereço(String rua, int numero, String bairro, String cep, Cidade cidade) {
			this.rua = rua;
			this.numero = numero;
			this.bairro = bairro;
			this.cep = cep;
			this.cidade = cidade;
		}

		protected void exibirEndereço() {
			System.out.println("Rua: " + rua + ", Nº: " + numero);
			System.out.println("Bairro: " + bairro);
			System.out.println("CEP: " + cep);
			System.out.println("Cidade: " + cidade.getNome());
			System.out.println("Estado: " + cidade.getEstado().getNome() + " - " + cidade.getEstado().getSigla());
		}
	}


