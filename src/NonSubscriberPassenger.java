public class NonSubscriberPassenger extends Passenger {
    private boolean discountCoupon;

    public NonSubscriberPassenger(String name , String id ,boolean discountCoupon){
        super(name,id);
        this.discountCoupon=discountCoupon;
    }

    @Override
    public double calculateTripCost(Route route){
        double price= route.getTripPrice();
        if(discountCoupon){
            price=price-(price*0.1);
        }
        return price;
    }
}
