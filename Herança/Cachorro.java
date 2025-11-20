package Herança;

public class Cachorro extends Animal {
    
    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }
    
    @Override
    public void emitirSom() {
        System.out.println("O cachorro late: Au Au!");
    }
    
    public void abanarRabo() {
        System.out.println("O cachorro está abanando o rabo.");
    }
}
