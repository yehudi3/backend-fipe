package br.com.concessionaria.Concessionaria.model;

public class Veiculo {
        private int codigo;
        private String nome;


    public  Veiculo() {}


    @Override
        public String toString() {
            return "Código: " + codigo + " | Nome: " + nome;
        }


        public String getNome() {
            return nome;
        }

        public int getCodigo() {
            return codigo;
        }
    }

