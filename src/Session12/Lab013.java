package Session12;

public class Lab013 {


    int myValue =10;

    // Parameterized method
    void add(int a, int b) {
        int result = a + b;
        System.out.println(result);
    }

    // Return type method
    int sub(int a, int b) {
        return a - b;
    }

    // Extra method that was missing
    void message() {
        System.out.println("Method call successful");
    }

    void multiply(int a, int b){
        int c = a*b;
        System.out.println("Multiplication result    " + c);

    }



    public static void main(String[] args) {

        Lab013 amit = new Lab013();

        amit.add(25, 50);
        amit.sub(75, 100);   // return value ignored here
        amit.message();

        System.out.println(amit.sub(75, 100));
        amit.multiply(2,8);

       // amit.myValue

        System.out.println(amit.myValue = 20);


    }
}

