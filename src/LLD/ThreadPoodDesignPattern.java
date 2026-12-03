package LLD;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

class WorkerThread  extends Thread{

    LinkedBlockingQueue<Runnable> workerQueue;
    boolean isShutDown;

    public WorkerThread(LinkedBlockingQueue<Runnable> tasks,boolean isShutDown) {
        this.workerQueue = tasks;
        this.isShutDown=isShutDown;
    }

    @Override
    public void run(){

        while (!isShutDown){
            try {
                Runnable task= workerQueue.take();
                task.run();
            }
            catch (InterruptedException e){
                System.out.println("Thread was interrupted");
                break;
            }
        }

    }

}

class WorkerThreadPool{

    LinkedBlockingQueue<Runnable> tasks;
   List<WorkerThread> workers;

    public WorkerThreadPool(LinkedBlockingQueue<Runnable> tasks, int workers) {
        this.tasks = tasks;
        this.workers= new ArrayList<>(workers);
        for (int i = 0; i < workers ; i++) {

            this.workers.add(new WorkerThread(this.tasks,false));
            this.workers.get(i).start();
        }
    }

    public void submit( Runnable aTask){
        tasks.offer(aTask);
    }
}
public class ThreadPoodDesignPattern {
    static void main() {

    }
}
