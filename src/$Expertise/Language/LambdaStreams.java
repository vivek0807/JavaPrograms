package $Expertise.Language;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.*;

/**
 Defines just one abstract method is called a functional Interface
 Since functional Interfaces can have same type of usage, java provides ready made helpful FIs
 **/
@FunctionalInterface
interface ShowFunctionalInterfaceExample{

    int add(int n1,int n2);
}

class ImplementsFunctionalInterface implements ShowFunctionalInterfaceExample{

    @Override
    public int add(int n1, int n2) {
        return n1+n2;
    }
}

/**
 *<h1>Four major used FIs</h1>
 * <li>Consumer/BiConsumer -> accept-> no return/li>
 * <li>Supplier->get-> pass a class to use get method</li>
 * <li>Predicate/BiPredicate->test-> pass two params to return boolean</li>
 * <li>Function/BiFunction ->apply-> take one/two params and returns R </li>
 */

class ShowFunctionExamples{

    public void showFunctionExamples(){


        // Connecting output of one Function to other using AndThen

        Function<String,String> calculateLength= (a)-> {
            System.out.println(a);
           return "The total length of String is "+a.length();
        };
        Function<Integer,String> toStringMaker= (a)->"The provided value is "+a.toString();
        //Connect the output of sencond to first
        System.out.println(toStringMaker.andThen(calculateLength).apply(5));
        //Reverse the Chain just reverses the execution
        System.out.println(calculateLength.compose(toStringMaker).apply(5));
        // Function.identity returns what is actually given to it
        Function<String,String> identityMaker= Function.identity();
        System.out.println(identityMaker.apply("5"));

        Map<String,String> mep= new HashMap<>();

        mep.computeIfAbsent("expression",calculateLength);
        System.out.println("Compute if absent gave "+mep.get("expression"));
    }
}
public class LambdaStreams {

    void  main(){
       ShowFunctionalInterfaceExample s= (a,b)->a-b;
        System.out.println(s.add(5,2));

        ImplementsFunctionalInterface implementsFunctionalInterface= new ImplementsFunctionalInterface();
        System.out.println(implementsFunctionalInterface.add(5,3));

        ShowFunctionExamples showFunctionExamples = new ShowFunctionExamples();
        showFunctionExamples.showFunctionExamples();
    }
}
