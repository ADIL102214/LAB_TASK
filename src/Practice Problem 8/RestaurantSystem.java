class Restaurant{
    private String name;
    Restaurant(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
    int estimateDeliveryTime(){
        return 40;
    }
    double calculateTotalBill(double foodPrice){
        double tax = foodPrice * 0.10;
        return foodPrice + tax;
    }
}
class FastFoodRestaurant extends Restaurant{
    FastFoodRestaurant(String name){
        super(name);
    }
    int estimateDeliveryTime(){
        return 20;
    }
    double calculateTotalBill(double foodPrice){
        double tax = foodPrice * 0.15;
        return foodPrice + tax;
    }
}
class FineDiningRestaurant extends Restaurant{
    FineDiningRestaurant(String name){
        super(name);
    }
    int estimateDeliveryTime(){
        return 60;
    }
}
public class RestaurantSystem {
    static void printOrder(Restaurant restaurant, double foodPrice){
        System.out.println("Restaurant : " + restaurant.getName());
        System.out.println("Delivery time : " + restaurant.estimateDeliveryTime() + " mins");
        System.out.printf("Total bill for food price %.2f : %.2f\n", foodPrice, restaurant.calculateTotalBill(foodPrice));
    }
    public static void main(String[] args){
        Restaurant r;
        r = new Restaurant("General Kitchen");
        printOrder(r, 1000);
        r = new FastFoodRestaurant("Hells Kitchen");
        printOrder(r, 1000);
        r = new FineDiningRestaurant("Rimbaldo");
        printOrder(r, 1000);
    }
}