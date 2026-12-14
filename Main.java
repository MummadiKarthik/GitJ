/**
 * Main
 */
/**
 * InnerMain
 */
  class InnerMain {
void kar(){
    System.out.println("hello");
}
    
}
public class Main extends InnerMain {
     void bar(){
        System.out.println("hi karthik");
     }
    public static void main(String[] args) {
        InnerMain a=new Main();
        a.kar();
       Main d=(Main)a;
       d.bar();
        //var args and static and syncinb binding
    }
}