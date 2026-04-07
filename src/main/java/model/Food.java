package model;

public abstract class Food implements Discountable {

  protected int amount;
  protected double price;
  protected boolean isVegetarian;

    protected Food(int amount, double price, boolean isVegetarian){
        setAmount(amount);
        setPrice(price);
        setVegetarian(isVegetarian);
    }

    @Override
    public double getDiscount(){
        return 0;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        isVegetarian = vegetarian;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

}
