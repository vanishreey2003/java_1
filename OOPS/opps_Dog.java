package OOPS;
class person2{
    String name="Adah";
    int age=19;
}
class dog{
    String name="charlie";
    String color="White";
    int age=4;
}
public class opps_Dog {
    public static void main(String[] args) {


        person2 obj1 = new person2();
        dog obj2 = new dog();
        System.out.println(obj1.name+" "+obj1.age);
        System.out.println(obj2.name+" "+obj2.color+" "+obj2.age);

    }
}
