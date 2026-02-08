


class main{

    static void main(String[] args){

        singletonP c1 =singletonP.getInstance();
        singletonP c2 =singletonP.getInstance();

        c1.AddOne();
        c2.AddOne();

        System.out.println("counter 1:"+ c1.counter);
        System.out.println("counter 2:"+ c2.counter);

        c2.AddOne();
         System.out.println("counter 2:"+ c2.counter);



    }

}