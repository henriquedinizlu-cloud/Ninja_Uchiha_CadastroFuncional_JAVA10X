package Desafio03Java10X;

public class Uchiha extends Ninja{

    //ATRIBUTO -> ITACHI
     String habilidadeEspecial;


    //METODO -> ITACHI
    public void mostrarHabilidadeEspecialItachi() {
/*        System.out.println("Eu sou o " + nome + ". Ativei o " + habilidadeEspecial + ", e vou derrotar o Pain!!");
        System.out.println(habilidadeEspecial);*/
    }

   /* AQUI EU EXTENDI O METODO E TODA VEZ QUE CHAMAR ELE VAI
    CHAMAR TUDO DA CLASSE NINJA->MÃE E VAI ADICIONAR ESSA STRING/ATRIBUTO DE BAIXO*/
    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Habilidade especial: " + habilidadeEspecial);



    }
}
