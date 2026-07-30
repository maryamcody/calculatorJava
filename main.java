import java.util.Scanner;
class calculator {
    int add(int a, int b){
        return a+b;
    }
    int sub(int a, int b){
        return a-b;

    }
    int mul(int a, int b){
        return a*b;
}

class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        calculator c=new calculator();
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(c.add(a,b));
        System.out.println(c.sub(a,b));
        System.out.println(c.mul(a,b));

    }
}
}
