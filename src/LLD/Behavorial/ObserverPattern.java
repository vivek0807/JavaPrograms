package LLD.Behavorial;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <h1>Observer Pattern</h1>
 * <h3>This pattern is when want that a change of state affects other registered objects</h3>
 * <h3>The Objects must be able to register and de register them from an observation</h3>
 * <li> To implement this we can simply have a list of Objects registered and on post
 * completetion or a dependent function can iterate though all teh objects to cal their
 * notify methods</li>
 * <li>1. Interface Subject has register and deregister methods and notify Methods</li>
 * <li>2. Interface Observer has methods update and setSubject</li>
 * <li>3. Topic class implements Subject and calls notifyAll after function call</li>
 * <li>4. Subscriber implements Observer and implements the Update method</li>
 */

interface SubscribableTopic{
    void registerObserver(Observable observer);
    void removeObserver(Observable observer);
    void notifyObserver(String message);

}

class TopicA implements SubscribableTopic{

    List<Observable> observers = new ArrayList<>();

    @Override
    public void registerObserver(Observable observer){
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observable observable){
        observers.remove(observable);
    }

    @Override
    public void notifyObserver(String message){
        for(Observable observer: observers){
            observer.update(message);
        }
    }


}

interface  Observable{
    void update(String message);
}

class ObsververOne implements Observable{

    String name;
    @Override
    public void update(String message){
        System.out.println("This is observer one "+message);
    }

    public ObsververOne(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj ==null || getClass() != obj.getClass())
            return  false;

        ObsververOne o= (ObsververOne) obj;
        return Objects.equals(name,o.name);
    }
}

class ObserverTwo implements Observable{

    String name;

    public ObserverTwo(String name){
        this.name=name;
    }
    @Override
    public void update(String message){
        System.out.println("This is observer two "+message);
    }

    @Override
    public boolean equals(Object o)
    {
        if(o==null || getClass() != o.getClass()){
            return false;
        }
        ObserverTwo that = (ObserverTwo) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}


public class ObserverPattern {
    public static void main(String[] args) {

        Observable observerOne = new ObsververOne("Observer One");
        Observable observerTwo = new ObserverTwo("Observer Two");

        SubscribableTopic topicA = new TopicA();
        topicA.registerObserver(observerOne);
        topicA.registerObserver(observerTwo);
        topicA.notifyObserver("Hello");
    }
}
