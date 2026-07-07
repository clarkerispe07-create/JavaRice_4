public class Main{
    public static void main(String[] args){
        Person person1 = new Person("Clark", 19);
        Person person2 = new Person("Lacky",22);
        person1.name = "";
        person1.introduce();
        person2.introduce();
    }
}