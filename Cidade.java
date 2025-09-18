package Modificadores;

public class Cidade {
	    private String nome;
	    private Estado estado;

	    public Cidade(String nome, Estado estado) {
	        this.nome = nome;
	        this.estado = estado;
	    }

	    protected String getNome() {
	        return nome;
	    }

	    protected Estado getEstado() {
	        return estado;
	    }
	}


