public class Zoo
{
    public static int feedAll(Animal[] animals)
    {
        int sum = 0;
        for(int i = 0; i < animals.length; i++)
        {
            animals[i].feed();
            sum += animals[i].dailyFoodGrams();
        }
        return sum;
    }
    public static void startSwimming(Swimmable[] swimmers)
    {
        for(int i = 0; i < swimmers.length; i++)
            swimmers[i].swim();
    }
    public static void startFlying(Flyable[] flyers)
    {
        for(int i = 0; i < flyers.length; i++)
            flyers[i].fly();
    }
    public static void main(String[] args)
    {
        Animal[] animals = {
            new Lion("Leo", 120),
            new Duck("Sunny", 2, 80),
            new Penguin("Pip", 12, 70),
            new Eagle("Sky", 5, 190),
            new Dolphin("Coral", 150),
            new Duck("Rio", 3, 95)
        };

        System.out.println("=== Feeding ===");
        int total = feedAll(animals);
        System.out.println("Total food: " + total + " g");

        int swimCount = 0;
        int flyCount = 0;
        for(int i = 0; i < animals.length; i++)
        {
            if(animals[i] instanceof Swimmable)
                swimCount++;
            if(animals[i] instanceof Flyable)
                flyCount++;
        }

        Swimmable[] swimmers = new Swimmable[swimCount];
        Flyable[] flyers = new Flyable[flyCount];
        int s = 0;
        int f = 0;
        for(int i = 0; i < animals.length; i++)
        {
            if(animals[i] instanceof Swimmable)
            {
                swimmers[s] = (Swimmable) animals[i];
                s++;
            }
            if(animals[i] instanceof Flyable)
            {
                flyers[f] = (Flyable) animals[i];
                f++;
            }
        }

        System.out.println();
        System.out.println("=== Swimming ===");
        startSwimming(swimmers);

        System.out.println();
        System.out.println("=== Flying ===");
        startFlying(flyers);
    }
}

// 1. feed מוגדרת ב-Animal. החישוב הוא של Penguin, שקוראת עם super לחישוב של Bird.
// 2. כי abstract רק אומר שאי אפשר ליצור ממנה אובייקט, ואין עוף שהוא סתם Bird.
// 3. לא, ל-Animal אין fly. בודקים instanceof Flyable, עושים המרה ואז קוראים ל-fly.
// 4. גם פינגווין היה Flyable, והוא לא עף.
