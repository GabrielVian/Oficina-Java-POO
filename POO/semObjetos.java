package POO;


public class semObjetos {
    public static void main(String[] args) {
        Pessoa joao = new Pessoa("João");
        joao.setIdade(20);
        joao.setPeso(70.5f);

        Pessoa maria = new Pessoa("Maria");
        maria.setIdade(22);
        maria.setPeso(60.0f);

        joao.apresentarSe();
        maria.apresentarSe();
    }
}
