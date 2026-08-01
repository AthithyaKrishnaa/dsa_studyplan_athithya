// exception handling

// try, catch, finally, throw, throws 
package array_strings_eh;

public class exceptionhandling {
    public static void main(String[] args){
        try{
            checkNum(2);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            int a=10;
            int b=0;
            int c= a/b;
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Finally block executed");   
        }
    }
    static void checkNum(int num) throws Exception{
        if(num<0){
            throw new Exception("Number is less than Zero");
        }else if(num==0){
            throw new Exception("Number is exactly Zero");
        }else{
            throw new Exception("Number is greater than Zero");
        }
    }
}