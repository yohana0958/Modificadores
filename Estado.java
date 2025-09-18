package Modificadores;

public class Estado {
	    private String nome;
	    private String sigla;

	    public Estado(String nome, String sigla) {
	        this.nome = nome;
	        this.sigla = sigla;
	    }

	    protected String getNome() {
	        return nome;
	    }

	    protected String getSigla() {
	        return sigla;
	    }
	}


