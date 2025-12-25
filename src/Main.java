public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        int myAge = 19;
        boolean consentAge = myAge >= 18;
        if (consentAge) {
            System.out.println("Если возраст человека равен " + myAge + " то он совершеннолетний.");
        } else {
            System.out.println("Если возраст человека равен " + myAge + " то он не достиг совершеннолетия, нужно немного подождать.");
        }


        System.out.println();
        System.out.println("Task2");
        int temperature = 0;
        boolean cold = temperature <= 5;
        if (cold) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку.");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки.");
        }

        System.out.println();
        System.out.println("Task3");
        int givenSpeed = 80;
        boolean exceededSpeed = givenSpeed > 60;
        if (!exceededSpeed) {
            System.out.println("Если скорость " + givenSpeed + " то можно ездить спокойно.");
        } else {
            System.out.println("Если скорость " + givenSpeed + " то придется заплатить штраф.");
        }

        System.out.println();
        System.out.println("Task4");
        int peopleAge = 23;
        if (peopleAge <= 1){
            System.out.println("Если ты такой маленький то просто сиди дома).");
        }else if (peopleAge >= 2 && peopleAge <= 6){
            System.out.println("Если возраст человека равен " + peopleAge + " то ему нужно ходить в детский сад.");
        }else if (peopleAge >= 7 && peopleAge <= 17){
            System.out.println("Если возраст человека равен " + peopleAge + " то ему нужно ходить в школу.");
        }else if (peopleAge >= 18 && peopleAge <= 24){
            System.out.println("Если возраст человека равен " + peopleAge + " то его место в университете.");
        } else{
            System.out.println("Если человеку больше " + peopleAge + " то ему пора ходить на работу.");
        }

        System.out.println();
        System.out.println("Task5");
        int childAge = 15;
        if (childAge < 5){
            System.out.println("Если возраст ребенка равен " + childAge + "  то он не может кататься на аттракционе.");
        } else if (childAge >= 5 && childAge <= 14){
            System.out.println("Если возраст ребенка равен " + childAge + " то ему можно кататься на аттракционе в сопровождении.");
        } else {
            System.out.println("Если возраст ребенка равен " + childAge + " то можно кататься без сопровождения.");
        }


        System.out.println();
        System.out.println("Task6");
        int peopleWantEnter = 60;
        int totalSeats = 102;
        int seats = 60;
        int remainingSeats = seats - peopleWantEnter;
        int remainingTotalNumbeSeats = totalSeats - peopleWantEnter;
        int standingPlaces = totalSeats - seats;
        int tooMuch = peopleWantEnter - totalSeats;
        if ( peopleWantEnter >= 60 && peopleWantEnter <102 ){
            System.out.println("В вагоне " + remainingTotalNumbeSeats + " свободных стоячих мест, сидячих мест нет!");
        } else if ( peopleWantEnter <= 59 && peopleWantEnter >= 0){
            System.out.println("В вагоне " + remainingSeats + " свободных сидячих мест и " + standingPlaces + " стоячих мест.");
        } else if (peopleWantEnter == 102){
            System.out.println("Все места заняты.");
        } else if (peopleWantEnter > 102){
            System.out.println("В вагоне больше нет сободных мест. " + tooMuch + " человек не поместится.");
        } else {
            System.out.println("ERROR");
        }


        System.out.println();
        System.out.println("Task7");
        int one = 3456;
        int two = 24573;
        int three = 986;
        if (one < two || one < three) {
            if (two > three) {
                System.out.println(two);
            } else {
                System.out.println(three);
            }
        }else {
            System.out.println(one);
        }
    }
}