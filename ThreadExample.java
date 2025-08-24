class myThread extends Thread {
    public void run() {

        System.out.println("The Thread is running ");

        try

        {
            Thread.sleep(500);

        } catch (InterruptedException e) {
            System.out.println("There is Interruption ");
        }
    }

public class ThreadExample{
    public static void main(String[] args) {
        
    myThread t=new myThread();
    t.start();
    }
}
