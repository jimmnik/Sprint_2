package model;

import static model.constants.Discount.DISCOUNT_FOR_RED_APPLE;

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
            return DISCOUNT_FOR_RED_APPLE;
        } else {
            return 0;
        }
    }
}
