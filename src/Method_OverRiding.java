public class Method_OverRiding {


    //same name
    //different class
    //same args (different retun type is acceptable)
    String eat() {
        System.out.println("Eat menthod class 1");
        return  "";
    }

    public static void main(String[] args) {
        Method_OverRiding method_OverRiding = new Method_OverRiding();
        method_OverRiding.eat();//this will only call its own class method
        Method_OverRiding_class2 methodOverRidingClass2=new Method_OverRiding_class2();
        methodOverRidingClass2.eat();//this will only call its own class method
        Method_OverRiding_class3 methodOverRidingClass3=new Method_OverRiding_class3();
        methodOverRidingClass3.eat();

    }
}

class Method_OverRiding_class2  {

    int eat() {
        System.out.println("Eat menthod class 2");
        return  0;
    }

}

class Method_OverRiding_class3  {

    float eat() {
        System.out.println("Eat menthod class 3");
        return 0;
    }


}
