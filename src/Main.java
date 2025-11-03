//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Route route1=new Route("Riyadh","Jeddah",300);
Route route2=new Route("abha","taif",500);

Car car1=new Car("1234",route1,3);
        Car car2=new Car("5678",route2,0);

        Passenger[] passengers=new Passenger[2];
        passengers[0]=new SubscriberPassenger("majd nasser","110010");
        passengers[1]=new NonSubscriberPassenger("fouz Riyadh","110020",true);



        for(Passenger p:passengers){
            try{
                if(p instanceof SubscriberPassenger){
                    System.out.println("Passenger: " + p.getName());
                    System.out.println("trip:  "+route1.getStartAddress()+" --> "+route1.getDestinationAddress());
                    p.reservecar(car1);
                    System.out.println("trip cost: "+p.calculateTripCost(route1));
                }else {
                    System.out.println("Passenger: " + p.getName());
                    System.out.println("trip from : "+route1.getStartAddress()+" --> "  +route2.getDestinationAddress());
                    p.reservecar(car2);
                    System.out.println("\n you are non subscribed");
                    System.out.println("trip cost : "+ p.calculateTripCost(route2));
                }
                System.out.println();
            }catch (Exception e){
                System.out.println("Ms."+p.getName()+":  soryy you cant reseve a car because "+e.getMessage());

            }
        }
    }
}