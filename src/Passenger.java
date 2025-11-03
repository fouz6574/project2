public abstract class Passenger {
    private String name;
    private String id;


    public Passenger(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return id;
    }

    public void setPhone(String phone) {
        this.id = phone;
    }
    public void reservecar(Car car) throws Exception{
        if(car.getMaxCapacity()==0){
            throw new Exception("car is full ");


        }else{
            System.out.println("car reserved succsseully for passenger "+ name);
        }

    }

public abstract double calculateTripCost(Route route);



}
