package $Expertise.Language;

import java.util.List;
import java.util.function.Function;

/**
 <h1>Java Generics</h1>
 <li>T- define the placeholder for input class Type</li>
 <li>R- return type clas declaration</li>
 <li>The below class defines 3 Dataclass requirement while creation </li>
 <li>Declared as Printer \Integer,String,Double\</li>
 */
class Printer <I ,S,D>{

    I integer;
    List<S> sTypeList;

    /**
     *<h2>Method shows method level generic declaration</h2>
     * <li>T tells that this method will use a new generic type T</li>
     * <li> I tells this method will return I and later are the parameters</li>
     * <li>If already declared in class then no need to re-declaring like I</li>
     */
   public <T> I genericMethod(I i, List<T> t){
      return i;
   }

    /**
     * <h2>Bounded generics-Single,multiple,recursive</h2>
     * <li>Used when you want A type must always be subType of B</li>
     * <li>This is to inherit the methods of parent dataType</li>
     * <li>Since child data class can be of any type hence we cannot use generic here in return</li>
     * <li>& operator is used to provide Multiple bounds with interface</li>
     */

    public <A extends StudentRecord & Function> Integer showRollNumber(A a){

        return a.getRollNumber();
    }

    /**
     * Since when using super keyWord the declaration can be of anyy class in the ladded, so it cannot be reused;
     */
    List<? super Double> numberCanBeNumberOrObject;

    public void  assigner(List<? super Double> randomList){
        numberCanBeNumberOrObject= randomList;
        randomList.add(2.0);
    }

    /**
     * Difference between extends and super
     *<li>extends is used for the case of class and below. This makes sure that below methods will definitely have methods of current class</li>
     *<li>super is used for the class and above, that means methods of super classes are spported but not of child</li>
     *<li>the list numberCanBeIntegerDouble will support supports GET as get is defined in number but ADD is specific to child classes</li>
     *<li>the numberCanBeNumberOrObject supports add as we need to create it with lowermost class and add will definitely be a part of it<li/>
     */
    protected void differentiator(List<? extends Number> numberCanBeIntegerDouble, List<? super Number> numberCanBeNumberOrObject)
    {
        numberCanBeIntegerDouble.getFirst();// AS GET IS A current class method child will always have it
        numberCanBeNumberOrObject.add(10); // as add will be defined by the passing class and will always its specific add method

    }
}

class StudentRecord {
    Integer rollNumber;

    StudentRecord(int rollNumber){
        this.rollNumber=rollNumber;
    }
    Integer getRollNumber(){
        return  this.rollNumber;
    }
}
public class Generics {
    public static void main(String[] args) {
        Function<Integer,Double> halfer= e-> (double) (e/2);
        System.out.println(halfer.apply(20));
        Printer<Integer,Integer,Integer> printer= new Printer<>();
    }
}
