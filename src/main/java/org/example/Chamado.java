package org.example;

public class Chamado implements Comparable<Chamado>{

    String Descricao;
    int prioridade;
    public Chamado(String descricao, int prioridade){
        this.Descricao = descricao;
        this.prioridade = prioridade;
    }
    @Override
    public int compareTo(Chamado outro) {
        return outro.prioridade-this.prioridade;
    }
}