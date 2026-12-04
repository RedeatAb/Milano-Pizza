# 🍕 Milano Pizza

Milano Pizza is a Java console app that takes pizza orders for a pizza shop. It was built for the **PIZZA-licious Capstone 2** project.

Instead of writing orders on paper, the shop can use this app to build each pizza, add drinks and garlic knots, see the total, and save a receipt.

---

## What It Can Do

- Build your own pizza: pick the crust, size, toppings, sauces, sides and stuffed crust
- Order any topping as "extra"
- Order a ready-made **Margherita** or **Veggie** pizza and change its toppings
- Add drinks (small, medium or large) and garlic knots
- See your order and total at any time
- Check out, then confirm or cancel
- Save each order as a receipt file named by date and time, like `20261203-234712.txt`
- Catch wrong input (like letters instead of numbers) and ask again

---

## How to Run It

1. Clone the repo:
   ```
   git clone https://github.com/RedeatAb/Milano-Pizza.git
   ```
2. Open the folder in **IntelliJ IDEA**.
3. Open `Program.java` and click the green ▶ **Run** button.
4. Follow the menus on the screen.

Receipts are saved in `src/main/resources/receipts`.

---

## How It Works

1. **Home screen:** start a new order or exit.
2. **Order screen:** add a pizza, drink or garlic knots, check out, or cancel.
3. **Checkout:** see every item and the total, then confirm (saves a receipt) or cancel.

```
================================
   Welcome to Milano Pizza
================================
1) New Order
0) Exit
```

---

## Prices

| | 8" | 12" | 16" |
|---|---|---|---|
| Pizza | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | +$0.50 | +$1.00 | +$1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | +$0.30 | +$0.60 | +$0.90 |

Other toppings, sauces and sides are free.
Drinks are $2.00, $2.50 or $3.00. Garlic knots are $1.50.

---

## Class Diagram

![Class diagram](diagrams/class-diagram.png)

---

## Main Classes

| Class | What it does |
|---|---|
| `Priceable` | An interface: anything you can buy has a price and a summary |
| `Pizza` | Holds the size, crust, stuffed crust and toppings, and works out the price |
| `Topping` | Parent class for all toppings. `Meat` and `Cheese` cost extra; regular toppings, sauces and sides are free |
| `MargheritaPizza`, `VeggiePizza` | Ready-made pizzas that extend `Pizza` |
| `Drink`, `GarlicKnots` | The other things you can order |
| `Order` | The cart: holds every item and adds up the total |
| `UserInterface` and the screen classes | Show the menus and ask the questions |
| `ReceiptWriter` | Saves the receipt file |

---

## Interesting Code

A pizza adds up its own price by asking each topping for its price:

```java
double toppingPrice = getToppings().stream()
        .mapToDouble(topping -> topping.getPrice(size))
        .sum();
```

The pizza doesn't need to know whether a topping is meat, cheese or a sauce. Each topping knows its own price. This is called **polymorphism**.

---

## Author

Redeat Abera