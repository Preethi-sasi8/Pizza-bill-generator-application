public class pizza {
  private int price;
  private boolean veg;
  private int extraCheese = 100;
  private int extraToppings = 150;
  private int backpack= 20;
  private int basepizzaPrice;
  private boolean isTakeAway = false;
  private boolean isExtraCheeseAdded = false;
  private boolean isExtraToppingsAdded = false;
  public pizza( boolean veg){
    this.veg = veg;
    if(this.veg){
      this.price = 300;
    }
    else{
      this.price = 400;
    }
    basepizzaPrice = this.price;

  }
  public void addExtraCheese(){
    isExtraCheeseAdded = true;
     
     this.price += extraCheese ;
  }
  public void addExtraToppings(){
    isExtraToppingsAdded = true;
    this.price += extraToppings ;
  }
  public void takeAway(){
    isTakeAway = true;
    this.price += backpack ;
  }
  public void getBill(){
    String bill ="";
       System.out.println("Base Pizza Price: " + basepizzaPrice);
       if(isExtraCheeseAdded){
        bill += "Extra Cheese Added: " + extraCheese + "\n";
       }    
         if(isExtraToppingsAdded){
          bill += "Extra Toppings Added: " + extraToppings + "\n";
         }
        if(isTakeAway){
                bill += "Take Away Charges: " + backpack + "\n";
        }
        bill += "Total Price: " + this.price + "\n";
        System.out.println(bill);
  }
}
