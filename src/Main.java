//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Задание 1");
        int firstFriday=2,i=0;

        for (i=1;i<=31;i++)
            if((i-firstFriday)%7==0){
                System.out.println("Сегодня пятница "+i+"-e число. Необходимо подготовить отчет.");

            }


        System.out.println("Задание 2: Первая версия (do-while)");

        int distance =10000;
        do{
            System.out.println("«Держитесь! Осталось " + (42195-distance) +" метров»");
            distance=distance+500;
        }while (distance<42195);

        System.out.println("Задание 2: Вторая версия (for)");
        distance=500;

        for(distance=500;distance<42195;distance+=500){

            System.out.println("«Держитесь! Осталось " + (42195-distance) +" метров»");

        }

        System.out.println("Задание 3:Первая версия (while)");

        int budget=500,  day=0;
        while (budget>0){

            day++;
            if (day%5==0){continue;}
            else{
                budget=budget-100;
                if(budget<0){break;}
            }
        }
        System.out.println("Вы можете оставить авто на парковке на "+day+" дней");

        System.out.println("Задание 3: Вторая версия (for)");

        day=0;
        for (budget=500;budget>0;){
            day++;
            if (day%5==0){continue;
            }
            else {budget=budget-100;
            }
            if (budget<0){break;}
        }
        System.out.println("Вы можете оставить авто на парковке на "+day+" дней");

        System.out.println("Задание 4");
        int month=0;
        double total=0;
        while (day>0){
            month++;
            total=total+15000;
            if (month%6==0){total=total+total*0.07;
            }
            System.out.println("На "+month+" месяц, у вас "+total+" рублей");
            if (total>12000000){break;}
        }

        System.out.println("Задание 5");

        int charge =20;
        int minute=0;
        int overheats =0;

        while (charge<100){

            minute++;

            if (minute%10==0){
                overheats++;
                System.out.println("Перегрев, зарядка остановлена на 2 минуты");
                minute=minute+2;
                continue;
            }
            else
            {
                charge=charge+2;
            }



            if(overheats>3)
            {
                System.out.println("Экстренное завершение зарядки, перегревов "+overheats+". Текущий заряд "+charge+"%");
                break;
            }
        }
        System.out.println("Время зарядки до " +charge+"% составило "+minute+" минут");

    }



}