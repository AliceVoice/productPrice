//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("Масса собаки: " + dog + " кг.");
        System.out.println("Масса кошки: " + cat + " кг.");
        System.out.println("Количество листов: " + paper + " штук.");

        System.out.println();

        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println("Масса собаки: " + dog + " кг.");
        System.out.println("Масса кошки: " + cat + " кг.");
        System.out.println("Количество листов: " + paper + " штук.");

        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;

        System.out.println();
        System.out.println("Масса собаки: " + dog + " кг.");
        System.out.println("Масса кошки: " + cat + " кг.");
        System.out.println("Количество листов: " + paper + " штук.");

        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog +4;
        System.out.println(frog);

        var firstBoxerWeight = 78.2;
        var secondBoxerWeight = 82.7;
        System.out.println("Общая масса 2ух бойццов: " + firstBoxerWeight + secondBoxerWeight + " кг.");
        System.out.println("Разница в весе 2ух бойцов: " + secondBoxerWeight % firstBoxerWeight + " кг.");

        var workTime = 640;
        var workDay = 8;
        var workers = workTime / workDay;
        System.out.println("Всего работников в компании - " + workers + " человек.");
        workers = workers + 94;
        System.out.println("Если в компании работает " + workers + " человек, то всего " + workers * workDay + " часов работы может быть поделено между сотрудниками.");

    }
}