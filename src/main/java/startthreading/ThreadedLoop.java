
package startthreading;

import java.util.logging.Level;
import java.util.logging.Logger;


public class ThreadedLoop extends Thread{
    @Override
    public void run()
    {
        for(int i=1;i<=10;i++)
        {
            try {
                System.out.println(i);
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(ThreadedLoop.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    public static void main(String[] args) {
       ThreadedLoop t1=new ThreadedLoop();
       ThreadedLoop t2=new ThreadedLoop();
//       t1.run();
//       t2.run();
       
       t1.start();
       t2.start();
    }
}
