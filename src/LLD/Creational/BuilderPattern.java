package LLD.Creational;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * <h1>Builder Pattern</h1>
 *  <li> Helps to initialize objects with partial parameters</li>
 *  <h2>Flow</h2>
 *  <li> Main class has a private constructor that takes the static builder class as parameter</li>
 *  <li> Inside the constructor we assign parameters one by one</li>
 *  <li> In the Builder class we make a constructor that take the mandator parameter as</li>
 *  <li>Do method chaining to return this at each call</li>
 *  <li>In the end we write build method to return the main class by calling the main class constructor with new keyword</li>
 *  <li>Pass the current Static builder class in it</li>
 */

class CollegeBuilder{

    String name;
    int numberOfFaculties;
    int numberOfStudents;
    Map<Integer, String> StudentRollNumber;
    Set<String> departments;
    private CollegeBuilder(Builder builder){
        this.name= builder.name;
        this.numberOfFaculties= builder.numberOfFaculties;
        this.numberOfStudents= builder.numberOfStudents;
        this.StudentRollNumber= builder.StudentRollNumber==null?new HashMap<>():builder.StudentRollNumber;
        this.departments= builder.departments==null?new HashSet<>():builder.departments;
    }

    public static class Builder{

        String name;
        int numberOfFaculties;
        int numberOfStudents;
        Map<Integer, String> StudentRollNumber;
        Set<String> departments;

        public Builder(String name){
            this.name=name;
            // Mandatory Constructor
        }

        public Builder numberOfFaculties(int numberOfFaculties){
            this.numberOfFaculties=numberOfFaculties;
            return this;
        }

        public Builder numberOfStudents(int numberOfStudents){
            this.numberOfStudents=numberOfStudents;
            return this;
        }

        public Builder StudentRollNumber(Map<Integer, String> StudentRollNumber){
            this.StudentRollNumber=StudentRollNumber;
            return this;
        }
        public Builder departments(Set<String> departments){
            this.departments=departments;
            return this;
        }

        public CollegeBuilder build(){
            return new CollegeBuilder(this);
        }

    }


    @Override
    public String toString() {
        return "CollegeBuilder{" +
            "name='" + name + '\'' +
            '}';
    }
}


public class BuilderPattern {
    public static void main(String[] args) {

        CollegeBuilder collegeBuilder = new CollegeBuilder.Builder("KLE").build();

        System.out.println(collegeBuilder.toString());
    }
}
