package Modificadores;

public class principal_teste {
	public static void main(String[] args) {
		Estado estado = new Estado("São Paulo", "SP");
		Cidade cidade = new Cidade("Itapetininga", estado);
		Endereço endereco = new Endereço("Rua das Flores", 123, "Centro", "18200-000", cidade);

		endereco.exibirEndereço();
	}
}
