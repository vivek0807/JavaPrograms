import java.io.*;
import java.sql.Time;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

class Car{
    int maxSpeed;
}

public class Main {


    public static void main(String[] args) throws IOException {
        Consumer<Integer> consumer =(x)->{
            while (x< 100){
                System.out.println("The value of x is "+x+"Current Thread "+Thread.currentThread().getName()+" "+LocalTime.now());
                x++;
            }
        };
        int x= 10;
        Thread thread = new Thread(()->consumer.accept(x));
        thread.start();

        Thread thread2 = new Thread(()->consumer.accept(x));
        thread2.start();

    }
}

