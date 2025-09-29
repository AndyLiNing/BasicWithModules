package dev.ning;

import dev.ning.lambda.SortPerson;
import dev.ning.thread.ThreadDemo;

enum Direction {
    NORTH, SOUTH, EAST, WEST
}
public class Main {
    public static void main(String[] args) {
        ThreadDemo.threadTest();

        System.out.println("Main finished");
    }

    private void lambda () {
        var a = new SortPerson();
        a.initPeople();
        System.out.println(a.sort());
    }

}