package enu.m;

public class Disciplina {
	    enum disciplina {
	        MATEMATICA, PORTUGUES, FISICA, QUIMICA, BIOLOGIA, HISTORIA, GEOGRAFIA,
	        SOCIOLOGIA, FILOSOFIA, INGLES, EDUCACAO_FISICA, ARTE
	    }

	    public static void main(String[] args) {
	        for (disciplina d : disciplina.values()) {
	            System.out.println("Disciplina: " + d);
	        }
	    }
	}


