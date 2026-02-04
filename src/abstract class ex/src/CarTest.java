public class CarTest {
    public static void main(String[] args) {
        //car array size of 6
        Car[] carInventory = new Car[6];

        //even number initialization
        carInventory[0] =  new NewCar("N2312", 18000, 2006, 2000, 3000, 2000);
        carInventory[2] =  new NewCar("N6467", 43000, 2006, 4000, 6000, 3000);
        carInventory[4] =  new NewCar("N0864", 24000, 2007, 1200, 2500, 0);

        //odd number initialization
        carInventory[1] =new UsedCar("U3425", 16000, 2003, 400, 40000, 0.15);
        carInventory[3] =new UsedCar("U2347", 8000, 1998, 700, 12000, 0.1);
        carInventory[5] =new UsedCar("U4739", 18000, 2005, 2400, 12000, 0.2);

        //updates both used and or new cars
        for(Car car : carInventory) {
            car.updateAssets();
        }
        
        System.out.printf("Total Assets of Dealer: %.2f" + "\n" , Car.getTotalAssets());
        System.out.printf("Total Assets of New Car: %.2f" + "\n" , NewCar.getTotalAssets());
        System.out.printf("Total Average of New Car: %.2f" + "\n" , NewCar.getTotalAssets() / NewCar.getNumOfNewCar());
        System.out.printf("Total Assets of Used Car: %.2f" + "\n" , UsedCar.getTotalAssets());
        System.out.printf("Total Average of Used Car: %.2f" + "\n\n" , UsedCar.getTotalAssets() / UsedCar.getUsedCarCount());

        //prints ALL information to console
        for (Car car : carInventory) {
            System.out.println(car);
        }
    }
    }

