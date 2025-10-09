import java.util.function.Consumer;

public class Car1 {
    public static void main(String[] args) {
        
        Engine engine1 = new GasEngine();
        Engine engine2 = new AyAyEngine();

        

        Car car = new Car(engine1);
        ECar ecar = new ECar(engine2);

        System.out.println(car.getName());
        car.Starting();
        car.Stopping();
        car.funning();

        System.out.println();

        System.out.println(ecar.getName());      
        ecar.Startin();
        ecar.Stoppin();
        ecar.funnin();
        
        System.out.println("===new Engine===");
        System.out.println("===============");

        System.out.println(car.getName());
        car.Upgrade(engine2);
        car.funning();

        //Functional Interface or anonymous class
        String name = "Lone Wolf";

        Lonely lone = new Lonely() {
            public void say(String words){
                System.out.println("I am a " + words);
            }
        };

        Lonely looney = new Lonely() {
            public void say(String words){
                System.out.println("Looney is a " + words);
            }
        };

        lone.say(name);
        looney.say(name);

        //lambda

        Lonely linlin = (words) -> System.out.println(words + " says : this is from Linlin implementation of functional interface in lambda form");

        linlin.say(name);

        System.out.println("=========");
        String changed = "A changed wolf";
        Consumer<String> conloner = linlin::say;
        conloner.accept(changed);


    }
}
interface Engine{
   void Start();
   void stop();
   void fun();
}

interface Lonely{
    void say(String words);
}

class Car{

    Engine engine;
    String name = "Car";
    public Car(Engine engine){
         this.engine = engine;
    }

    public String getName(){
        return this.name;
    }

    public void Starting(){
         this.engine.Start();
    }

    public void Stopping(){
        this.engine.stop();
    }
    public void funning(){
        this.engine.fun();
    }
    public void Upgrade(Engine engine){
        this.engine = engine;
    }
}

class GasEngine implements Engine{
    public void Start(){
    System.out.println("This k.engine is starting");
   }
   public void stop(){
    System.out.println("Stopped to gas");
   }
   public void fun(){
    System.out.println("Proceed to rollerskate");
   }
}

class AyAyEngine implements Engine{
    public void Start(){
    System.out.println("This AyAy.engine is starting");
   }
   public void fun(){
    System.out.println("Proceed to fly");
   }
   public void stop(){
    System.out.println("Proceed to recharge");
   }
}

class ECar {

    Engine engine;
    String name = "E.Car";
    public ECar(Engine engine){
         this.engine = engine;
    }

    public String getName(){
        return this.name;
    }

    public void Startin(){
         this.engine.Start();
    }

    public void Stoppin(){
        this.engine.stop();
    }
    public void funnin(){
        this.engine.fun();
    }
    
}