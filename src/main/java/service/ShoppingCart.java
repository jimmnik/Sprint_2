package service;

import model.Food;

public class ShoppingCart {
    Food[] food;

    public ShoppingCart(Food[] food){
        this.food = food;
    }

    public double amountWithoutDiscount(){
        double result = 0;
        for (int i = 0; i < food.length; i++) {
            result = result + (food[i].getAmount() * food[i].getPrice());
        }
        return result;
    }

    public double amountWithDiscount(){
        double result = 0;

        for (int i = 0; i < food.length; i++) {
            result = result + (food[i].getAmount() * food[i].getPrice() * discount(food[i]));
        }
        return result;
    }

    public double amountVegWithoutDiscount(){
        double result = 0;
        for (int i = 0; i < food.length; i++) {
            if (food[i].isVegetarian()) {
                result = result + (food[i].getAmount() * food[i].getPrice());
            }
        }
        return result;
    }

    public double discount(Food food){
        if (food.getDiscount() != 0){
            return food.getDiscount() * 0.01;
        }else{
            return 1;
        }
    }
}