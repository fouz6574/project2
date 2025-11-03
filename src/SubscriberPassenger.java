public class SubscriberPassenger extends Passenger {
    public SubscriberPassenger(String name,String id){
        super(name,id);
    }
    @Override
    public double calculateTripCost(Route route){
        return route.getTripPrice()*0.5;
    }
}
