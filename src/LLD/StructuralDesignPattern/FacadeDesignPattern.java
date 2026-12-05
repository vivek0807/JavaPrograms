package LLD.StructuralDesignPattern;

import java.util.function.Function;

/**
 * Problem it solves- Degates multiple service calls on own, Use case - Deployment activities/ Concierge in a hotel
 */

interface facade{
    void runFunctionOne();
    Function<String,Integer> runFunctionTwo();
}

class ServiceA implements  facade{

    @Override
    public void runFunctionOne() {
        System.out.println("Runningfunction 1 Service A");
    }

    @Override
    public Function<String, Integer> runFunctionTwo() {
        return (x)->{return Integer.valueOf(x);
        };
    }
}

class ServiceB implements  facade{

    @Override
    public void runFunctionOne() {
        System.out.println("running function 1 Service B");
    }

    @Override
    public Function<String, Integer> runFunctionTwo() {
        return (x)->{return Integer.valueOf(x);};
    }
}

class ServiceFacade{

    ServiceA serviceA;
    ServiceB serviceB;

    public ServiceFacade(ServiceA serviceA, ServiceB serviceB) {
        this.serviceA = serviceA;
        this.serviceB = serviceB;
    }

    void startProcess(){
        serviceA.runFunctionOne();
        System.out.println(serviceB.runFunctionTwo().apply("5"));
        serviceB.runFunctionOne();
        System.out.println(serviceA.runFunctionTwo().apply("10"));
    }
}
public class FacadeDesignPattern {
    static void main() {
        ServiceA serviceA = new ServiceA();
        ServiceB serviceB = new ServiceB();

        ServiceFacade serviceFacade = new ServiceFacade(serviceA,serviceB);

        serviceFacade.startProcess();


    }
}
