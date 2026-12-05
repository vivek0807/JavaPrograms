package LLD;

import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Consumer;

class Buffer<T>{
    LinkedBlockingQueue<T> messageQueue;
    int capacity;

    public Buffer(LinkedBlockingQueue<T> messageQueue, int capacity) {
        this.messageQueue = messageQueue;
        this.capacity = capacity;
    }

    public synchronized void push(T message){
        while (messageQueue.size()== capacity){
            try{
            wait();}
            catch (InterruptedException i){
                System.out.println("thread was ineterrupted");
            }
        }

        messageQueue.offer(message); // auto waits if queue is full
        notifyAll();
    }

    public synchronized T pull(){

        while (messageQueue.isEmpty()){
            try {
                wait();
            }
            catch (InterruptedException i){
                System.out.println( " Thread was interrupted "+i);
            }
        }
        notifyAll();
        return messageQueue.poll();
    }
}


class Producer{
    ArrayList<String> messages;

    public Producer(ArrayList<String> messages) {
        this.messages = messages;
    }

    void pushMessages(){
        Buffer<String> messageQueue= new Buffer<>(new LinkedBlockingQueue<>(),10);
        int i=0;
        for (String message:messages){

            Consumer<String> c= messageQueue::push;
            new Thread(()->c.accept(message)).start();
            i+=1;
        }
    }

    void pullMessage(){

    }
}

public class ProducerConsumerPattern {
}
