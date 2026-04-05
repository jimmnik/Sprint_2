package model;

import static model.constants.Discount.discountForRedApple;

public class Apple extends Food{
    private String colour;

    public Apple(int amount, double price, String colour)
    {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount(){
        if (colour.equals("red")){
            return discountForRedApple;
        } else {
            return 0;
        }
    }
}
