//package flow-of-java-program-execution;

public class Flow {
    public static void main(String args[]){
        Program p = new Program(12,12334.34);
        p.instance();
    }
}
        
        
class Program{
    
        private int a;
        private static double fee;
        Program(int a, double fee){
            this.a=a;
            Program.fee=fee;
            System.out.println("Constructor block");
        }
        static{
            System.out.println("Static block");
        }
        {
            System.out.println("instance block");
        }
        public void instance(){
            System.out.println("Instance method  ");
            System.out.println("values of student  id and fee "+a+", "+fee);
        }
        public static void staticMethod(){
            System.out.println("Static method");
        }
}