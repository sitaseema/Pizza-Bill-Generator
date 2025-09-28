class Pizza{

    int price;
    boolean isVeg;

    int basePrice;

    boolean isExtraCheese;
    boolean isExtraToppings;
    boolean isTakeAway;

    Pizza(boolean b)
    {
        isVeg=b;
        if(isVeg)
        {
            price=300;
            basePrice=price;
        }
        else{
            price=400;
            basePrice=price;
        }
    }

    public void addExtraCheese()
    {
            price+=100;
            isExtraCheese=true;
    }
    public void addExtraToppings()
    {
        price+=150;
        isExtraToppings=true;
    }

    public void addTakeAway()
    {
        price+=20;
        isTakeAway=true;
    }

    public void getBill()
    {
        System.out.println("base price of pizza is : "+basePrice);

        if(isExtraToppings)
        {
            System.out.println("Extra toppings added : "+150);
        }
        if(isExtraCheese)
        {
            System.out.println("Extra cheese added : "+100);
        }
        if(isTakeAway)
        {
            System.out.println("Extra Take Away added : "+20);
            
        }

        System.out.println("total bill amount : "+price);
       
    }


}