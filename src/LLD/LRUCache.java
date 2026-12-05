package LLD;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;



class Student{
    int rollNumber;

    String name;

    public Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return rollNumber == student.rollNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rollNumber);
    }
}

class Department{

    String department;
    List<String> courses;

    public Department(String department, List<String> courses) {
        this.department = department;
        this.courses = courses;
    }
}

class Node<K,V>{

    K key;
    V value;

    public Node(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    @Override
    public int hashCode() {
        return this.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj==null || getClass()!=obj.getClass()) return  false;
        return this.key.equals(((Node<?, ?>) obj).getKey());
    }
}

class LRUService<K,V>{


    LinkedList<Node<K,V>> valuesList;

    HashMap<K,Node<K,V>> keyStore;

    int size;
    public LRUService( LinkedList<Node<K,V>> valuesList, HashMap<K, Node<K,V>> keyStore) {

        this.valuesList = valuesList;
        this.keyStore = keyStore;
        this.size=5;
    }

    BiFunction<K,Node<K,V>,Node<K,V>> addNode=(x,y)->{
        if (valuesList.size()==size ){
            valuesList.removeLast();
        }
        else {
            valuesList.remove(y);
        }
        valuesList.addFirst(y);
        return y;
    };



    void put(Node<K,V> node){

        keyStore.computeIfPresent(node.getKey(),addNode);// the value from get is itself transferred to the value

    }

    public Node<K,V> get(K key){
     Node<K,V> node = keyStore.get(key);
     if (node!=null){
         valuesList.remove(node);
         valuesList.addFirst(node);
         return node;
     }
     return null;
    }
}
public class LRUCache {
    static void main() {

        LinkedList<Node<Student,Department>> linkedList = new LinkedList<>();

        LRUService<Student,Department> lruService = new LRUService<>(linkedList,new HashMap<Student,Node<Student,Department>>());


    }
}
