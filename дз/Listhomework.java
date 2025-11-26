package lists;

import java.util.ArrayList;
import java.util.List;

public class Listhomework {
    public static void main(String[] args) {

        System.out.println("==================");
        System.out.println("number 1");
        List<String> games = new ArrayList<>();
        games.add("cs2");
        games.add("left 4 dead");
        games.add("valorant");
        games.add("witcher3");
        games.add("uncharted");
        games.add("the last of us");
        System.out.println(games);
        games.remove(2);
        System.out.println(games);

        System.out.println("==================");
        System.out.println("number 2");


        List<Integer> chisla = new ArrayList<>();
        chisla.add(1);
        chisla.add(2);
        chisla.add(3);
        chisla.add(4);
        chisla.add(5);
        chisla.add(6);
        chisla.add(7);
        chisla.add(8);
        chisla.add(9);

        chisla.set(1, 100);
        System.out.println(chisla);


        System.out.println("==================");
        System.out.println("number 3");
        List<String> myStudents = new ArrayList<>();
        myStudents.add("Said");
        myStudents.add("renat");
        myStudents.add("maga");
        myStudents.add("Said");
        myStudents.add("renat");
        myStudents.add("maga");
        myStudents.add("Said");
        myStudents.add("renat");
        myStudents.add("maga");


        System.out.println(myStudents.indexOf("maga"));

        System.out.println(myStudents.lastIndexOf("maga"));




    }
}
