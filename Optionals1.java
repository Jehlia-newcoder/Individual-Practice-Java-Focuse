import java.util.ArrayList;
import java.util.Optional;

public class Optionals1 {
    public static void main(String[] args) {

        ArrayList<Person> peoples = new ArrayList<>();
        peoples.add(new Person("Jehkko"));
        peoples.add(new Person("Jehrah"));
        peoples.add(new Person("Jehsab"));
        peoples.add(new Person("Jehsha"));

        
        String search = "Jehkko";
        //System.out.println(findPerson(search ,peoples));


        //with optional
        Optional<Person> optionalPerson = findOptionalPerson(search, peoples);
        optionalPerson.ifPresent(System.out::println);
        // optionalPerson.map(Person::smile).orElse("No one");//dont know.
        optionalPerson.ifPresentOrElse(System.out::println,() -> System.out.println("Oops, not in our system"));
    }

static Person findPerson(String name, ArrayList<Person> people){
    for(Person p: people){
        if(p.getName().equals(name)){
            return p;
        }
    }
    return null;
}

//with optionals

static Optional<Person> findOptionalPerson(String name, ArrayList<Person> people){
    for(Person p: people){
        if(p.getName().equals(name)){
            return Optional.of(p);
        }
}
return Optional.empty();
}

}
class Person{

    String name;
    String smile;
    Person(String name){
        this.name = name;
        this.smile = "Yes, smilling";
    }

    public String getName(){return this.name;}

    @Override
    public String toString(){
        return this.name;
    }

}