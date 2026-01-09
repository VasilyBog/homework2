public class Main {
    public static void main(String[] args) {
// Exercise 1
            System.out.println("***Exercise 1***");
            var dog = 8.0;
            var cat = 3.6;
            var paper = 7637894;
            System.out.println("Dog="+dog+"; Cat="+cat+"; Paper="+paper);
// Exercise 2
            System.out.println("***Exercise 2***");
            dog = dog+4;
            cat = cat+4;
            paper = paper+4;
            System.out.println("Dog="+dog+"; Cat="+cat+"; Paper="+paper);
// Exercise 3
            System.out.println("***Exercise 3***");
            dog = dog-3.5;
            cat = cat-1.6;
            paper = paper-7639;
            System.out.println("Dog="+dog+"; Cat="+cat+"; Paper="+paper);
// Exercise 4
            System.out.println("***Exercise 4***");
            var friend = 19;
            System.out.println("friend="+friend);
            friend = friend+2;
            System.out.println("friend="+friend);
            friend = friend/7;
            System.out.println("friend="+friend);
// Exercise 5
            System.out.println("***Exercise 5***");
            var frog=3.5;
            System.out.println("frog="+frog);
            frog = frog*10;
            System.out.println("frog="+frog);
            frog = frog/3.5;
            System.out.println("frog="+frog);
            frog = frog+4;
            System.out.println("frog="+frog);
// Exercise 6
            System.out.println("***Exercise 6***");
            var weightBoxer1 = 78.2;
            var weightBoxer2 = 82.7;
            var commonWeightBoxers = weightBoxer1+weightBoxer2;
            var differenceWeightBoxers = weightBoxer2-weightBoxer1;
            System.out.println("Common weight of both boxers="+commonWeightBoxers+"kg; Difference of these boxer's weights="+differenceWeightBoxers+"kg");
// Exercise 7
            System.out.println("***Exercise 7***");
            var differenceWeightBoxers2 = weightBoxer2%weightBoxer1;
            System.out.println("Difference of these boxer's weights="+differenceWeightBoxers2+"kg");
// Exercise 8
            System.out.println("***Exercise 8***");
            var totalHours = 640;
            var shiftHours = 8;
            var totalWorkers = totalHours/shiftHours;
            System.out.println("Всего работников в компании — "+totalWorkers+" человек");
            double newTotalWorkers = totalWorkers+94;
            var newShiftHours = totalHours/newTotalWorkers;
            System.out.println("Если в компании работает "+newTotalWorkers+" человека, то всего "+newShiftHours+" часа работы может быть поделено между сотрудниками.");

    }
}