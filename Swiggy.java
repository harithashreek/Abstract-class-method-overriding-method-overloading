abstract class  Main{
abstract void Payment();
}
class CashOnDelivery extends Main{
void Payment(){
System.out.println("Amount can be paid when the food delivered");
}
}
class UPI extends Main{
void Payment(){
System.out.println("Paythrough UPI transactions");
}
}
class CreditCard extends Main{
void Payment(){
System.out.println("Pay through card");
}
}
class Swiggy{
public static void main(String[] args){
CashOnDelivery c = new CashOnDelivery();
c.Payment();
UPI u = new UPI();
u.Payment();
CreditCard d = new CreditCard();
d.Payment();
}
}







