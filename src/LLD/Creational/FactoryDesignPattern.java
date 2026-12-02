package LLD.Creational;

/**
 * <h1>Factory design Pattern</h1>
 * <h2>Usecases</h2>
 * <li>Used for Seggregating the creation logic away from business logic</li>
 * <li>Creator-> Abstract class with Create method that returns the Concrete Product</li>
 * <li>Creator -> Abstract class also can have the common methods for the Product that calls the interface method</li>
 * <li> Concrete Creator extend the class to create each kind of product</li>
 * <li> Main service class declares the Abstract creator type as datatype</li>
 * <li>Main service class creates new Object of the desired factory type and calls the native method that internally calls the product method</li>
 */
interface Notification{
  void send(String message);
}

class SmsNotification implements Notification{

  @Override
  public void send(String message){
    System.out.println("Your Notification message via sms "+message);
  }
}

class WhatsAppNotification implements Notification{

  @Override
  public void send(String message){
    System.out.println("Your Notification message via whatsapp "+message);
  }
}

abstract class NotificationFactory{
  Notification notification;

  public  abstract Notification createNotification();
  public void send(String message){
    notification= createNotification();
    notification.send(message);
  }
}

class SmsNotificationFactory extends NotificationFactory{

  @Override
  public Notification createNotification(){
    return  new SmsNotification();
  }
}

class WhatsAppNotificationfactory extends NotificationFactory{

  @Override
  public Notification createNotification() {
    return  new WhatsAppNotification();
  }
}
public class FactoryDesignPattern {

    public static void main(String[] args) {
      NotificationFactory notificationFactory;

      notificationFactory= new WhatsAppNotificationfactory();
      notificationFactory.createNotification();
      notificationFactory.send("Hello");

      notificationFactory= new SmsNotificationFactory();
      notificationFactory.send("Hello");

    }
}
