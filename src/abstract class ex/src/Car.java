 abstract class Car {
     String id;
     int year;
     double basePrice;
     double commission;
    static double totalAssets=0;

    //default
     Car() {
        id="";
        year=0;
         basePrice=0;
        commission=0;
    }

    //iniitializer
     Car(String eid, int eyear, double ecommission, double eprice){
        id=eid;
        year=eyear;
        commission=ecommission;
         basePrice=eprice;
    }

    //string print method
    @Override
    public String toString() {
        return String.format("Vehicle ID:\n"+getId()+"\n"+"Model Year:\n"+getYear()+"\n"+"Base Price:\n"+getBasePrice()+"\n"+"Commissiom:\n"+getCommission()+"\n");
    }
    //total added assets = used and new car assets altogether
    static void addTotalAssets(double assets) {
         totalAssets+=assets;
     }

    //abstract void methods
    abstract void updateAssets();
     abstract double getMileage();
    abstract String goodBusiness();


    //getters
     String getId() { return id; }
     int getYear() { return year; }
     double getBasePrice(){ return basePrice; }
     double getCommission(){  return commission; }
     static double getTotalAssets(){ return totalAssets; }


    //setters
     void setId(String id) { this.id=id; }
     void setYear(int year){  this.year=year; }
     void setBasePrice(double price){ this.basePrice=price; }
     void setCommission(double commission) { this.commission=commission; }
}
