public class MethodOverloading {


        int add(int a,int b){
            return a + b;
        }
        double add(double a,double b, double c){
            return a + b + c;
            //Comment
        }

    public static void main(String[] args) {
        MethodOverloading Result = new MethodOverloading();

        System.out.println("Addition of integer value: " + Result.add(10,20));

        System.out.println("Addition of Double value: " + Result.add(10.50,11.25,10.20));

    }
}
