interface Notification{
void send();
}
class EmailNotification implements Notification{
public void send(){
System.out.println("Send the notification through mail");
}
}
class SmsNotification implements  Notification{
public void send(){
System.out.println("Send through SMS");
}
}
class WhatsAppNotification implements Notification{
public void send(){
System.out.println("Send through WhatsApp");
}
}
class Main{
public static void main(String[] agrs){
EmailNotification e = new EmailNotification();
SmsNotification s = new SmsNotification();
WhatsAppNotification w = new WhatsAppNotification();
e.send();
s.send();
w.send();
}
}
