 class NewCar extends Car {
    double option;
    double rebate;
    static int numOfNewCar=0;
    static double totalAssets=0;

    //default
     NewCar() {
        option=0;
        rebate=0;
    }

    //initializer
     NewCar(String eid, double eprice, int eyear, double ecommission, double eoption, double erebate){
        super(eid,eyear,ecommission,eprice);
        option=eoption;
        rebate=erebate;
        numOfNewCar++;
    }

    //calculates the total cost
    double computeTotal(){
        return (getBasePrice()+getOptionCost()+getCommission()-getRebate());
    }

     //adds calculated total to total assets
     //adds calculated total to total assets for new cars
     @Override
     void updateAssets() {
         totalAssets+= computeTotal();
            Car.addTotalAssets(computeTotal()); //adds calculated total to total assets
     }

    //string print method
    @Override
    public String toString() {
    return "New Car:\n"+super.toString()+String.format("Option Cost:\n"+getOptionCost()+"\n"+"Rebate:\n" +
            getRebate()+"\n"+"Total Cost:\n"+computeTotal()+"\n"+"Deal:\n" + goodBusiness()+"\n");
    }

    //getters
    double getOptionCost() { return option; }
    double getRebate() { return rebate; }
    static int getNumOfNewCar() { return numOfNewCar; }
    static double getTotalAssets() { return totalAssets; }
     @Override
     double getMileage() {
         return 0;
     }
     @Override
     String goodBusiness() {
         if(getCommission()>=getBasePrice()*0.08) {
             return"Good";
         } else {
             return"Bad";
         }
     }

    //setters
    void setOptionCost(double optionCost){  this.option=optionCost; }
    void setRebate(double rebate) { this.rebate=rebate; }
}
