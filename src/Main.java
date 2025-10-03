//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//task1
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);
//task2
        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);
//task 3
        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);
//task 4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend/7;
        System.out.println(friend);
//task5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog/3.5;
        System.out.println(frog);
        frog = frog - 4;
        System.out.println(frog);
//Task 6
        var boxersWeight1 = 78.2;
        var boxersWeight2 = 82.7;
        var totalWeight = boxersWeight1 + boxersWeight2;
        System.out.println("Общий вес бойцов равен " + totalWeight + " кг");
        var massDifference = boxersWeight1 - boxersWeight2;
        System.out.println("Разница в весе спортсменов " + massDifference + " кг");
//Task 7
        var weightDifference = boxersWeight2 % boxersWeight1;
        System.out.println("Разница в весе спортсменов " + weightDifference + " кг");
//Task 8
        var totalWorkingHours = 640;
        var employeeWorkHours = 8;
        var employers = totalWorkingHours/employeeWorkHours;
        System.out.println("Всего работников в компании — " + employers + " человек");
        employers = employers + 94;
        totalWorkingHours = employers * employeeWorkHours;
        System.out.println("Если в компании работает " + employers + " человек, то всего " + totalWorkingHours + " часов работы может быть поделено между сотрудниками");


    }
}