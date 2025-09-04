public class Method_Overloading {


    //same name
    //same class
    //different args
    void run() {
        System.out.println("Run method");
    }

    void run(String name) {
        System.out.println("Run method with name: " + name);
    }

    void run(int age) {
        System.out.println("Run method with age: " + age);
    }

    void run(boolean developer) {
        System.out.println("Run method with Status: " + developer);
    }

    public static void main(String[] args) {
        Method_Overloading method_overloading = new Method_Overloading();
        method_overloading.run();
        method_overloading.run(50);
        method_overloading.run("Rashid");
        method_overloading.run(true);
    }
}
