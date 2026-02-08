

public class singletonP{

    public int counter=0;
// Second, create a static instance of the same class
    private static singletonP instance=null;

//The first step to apply the Singleton pattern is to make the constructor private so that no object can be created using new.
    private singletonP(){}
    

    public void AddOne(){
        counter++;
    }

// Third, provide a public static method to return the single instance
    public static singletonP getInstance(){
        if(instance==null){
            instance=new singletonP();
        }
        return instance;

    }

}