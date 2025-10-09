package Individual_Practice;
//Not Right.

//when making exception class it must be as specific problem as much as possible.
class LukeHatesZeroException extends Exception{
    public LukeHatesZeroException(String str){
        //in the exception class theres method that prints the parse string as the e.
       super(str);
    }

public class Exceptionn {

    public static void checkNum(int num) throws LukeHatesZeroException{

    if(num == 0){
        throw new LukeHatesZeroException("In this, is LukeHatesZeroException in checkNum static method. Luke cant divide by zero. Hes going into seclusion now. ");
    }
}
     public static void main(String[] args) {
        //exception error : 
        //Compile time error: ex. System.out.Println - It shows in terminal whats wrong. : easy to solve
        //Run time error: working at first but suddenly stops. - game suddenly stops : Exceptions : 
        //You need to figure to Handle so application will still continue and not stops
        //Logical error:

        //try catch ...  imagine a kid ur handling runs, you catch it.  
        //try: try this code, if works then use this normally.
        //catch: if it errors, catch it and let the application run continously. and not let the kid disrupt it.
        //


        int i = 0;
        int j = 0;

        try{
            checkNum(j);
        }
        catch(LukeHatesZeroException e){
           System.out.println(e.getMessage());
        }
        int nums[] = new int[5];

        try
        {
            // j = 18/i;
            j = 0;
            //if j line is error, it wont execute under and immediately jumps to the catch code.
            
            //this throw , if true will show on as the e in catch block statement + e. Meaning will represent as e.
            //You can create your own exception.
            if(j == 0)
               throw new LukeHatesZeroException("Luke dont want to divice in zero");
            
            if(j == 2)
                throw new ArithmeticException("Luke is stubborn. He doesn't want to divide in 2");
            
            // System.out.println(nums[1]);
            // System.out.println(nums[5]);
        }
        catch(LukeHatesZeroException e)
        {
            System.out.println("Luke cannot divide numbers, hes a jedi not a mathematician (there was no school in tattooine) " + e);
            //catch can be solved not only to inform mistake but to solve it too. 
            // j = 18/1;
            //e.printStackTrace(); prints stack from methods onto where the error comes from or catched from in many heirarchies scenarios
            e.printStackTrace();
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println("Its outside of force. Which universe are you from?");
        }
        catch(java.lang.Exception e)
        {
            System.out.println("You made a mistake, now old man luke died. " + e);
        }

        System.out.println(j);
        System.out.println("Bye");
    }
}}
