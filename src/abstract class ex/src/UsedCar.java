 class UsedCar extends Car {
    double mileage;
    double rateOfDepreciation;
    static int usedCarCount=0;
    static double totalAssets=0;

    //default
    UsedCar() {
        mileage=0;
        rateOfDepreciation=0;
    }

    //initializer
    UsedCar(String eid, double eprice, int eyear, double ecommission, double emileage, double erate){
        super(eid, eyear, ecommission, eprice);
        mileage = emileage;
        rateOfDepreciation = erate;
        usedCarCount++;
    }

    //calculates total
     double computeTotal() {
         return (getBasePrice()-getMileage()*getRateOfDepreciation()+getCommission());
     }

     //adds calculated total to total assets
     //adds calculated total to total assets for used cars
     @Override
     void updateAssets() {
         totalAssets+= computeTotal();
         Car.addTotalAssets(computeTotal());
     }

     //string print method
     @Override
     public String toString() {
         return "Used Car:\n"+super.toString()+String.format("Mileage:\n"+getMileage()+"\n"+"Total Cost:\n"+computeTotal()+"\n"+"Deal:\n" + goodBusiness()+"\n");
     }

     //getters
     double getRateOfDepreciation() { return rateOfDepreciation; }
     static int getUsedCarCount() { return usedCarCount; }
     static double getTotalAssets() { return totalAssets; }
     @Override
     double getMileage() {
         return mileage;
     }
     @Override
     String goodBusiness() {
         if(getCommission()>=getBasePrice()*0.04) {
             return"Good";
         } else {
             return"Bad";
         }
     }

     //setters
     void setRateOfDepreciation(double rateOfDepreciation){ this.rateOfDepreciation = rateOfDepreciation; }
     void setMileage(double mileage) { this.mileage = mileage; }
}
