import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Curso cursoJava = new Curso();
        cursoJava.setTitulo("curso de java");
        cursoJava.setDescricao("curso de streams em java");
        cursoJava.setCargaHoraria(5);

        Curso cursoPython = new Curso();
        cursoPython.setTitulo("curso de python");
        cursoPython.setDescricao("desenvolvimento de API com Fastfy");
        cursoPython.setCargaHoraria(5);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("mentoria de java");
        mentoria1.setDescricao("descrição mentoria java");
        mentoria1.setData(LocalDate.now());

        Bootcamp bootcampBackEnd = new Bootcamp(
                "BackEnd Master",
                "Bootcamp com foco em BackEnd",
                LocalDate.now()
        );
        bootcampBackEnd.getConteudos().add(cursoJava);
        bootcampBackEnd.getConteudos().add(cursoPython);
        bootcampBackEnd.getConteudos().add(mentoria1);

        Dev jota = new Dev();
        jota.setNome("João");
        jota.inscreverBootcamp(bootcampBackEnd);
        System.out.println("Conteudos Incritos" + jota.getConteudosInscritos());
        jota.progredir();
        jota.progredir();
        jota.progredir();
        System.out.println("Conteudos Incritos: " + jota.getConteudosInscritos());
        System.out.println("Conteudos Concluidos: " + jota.getConteudosInscritos());
        System.out.println("Xp: " + jota.calcularXpTotal());


    }
}