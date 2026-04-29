package com.streampractice;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class App
{
    public static void main( String[] args ){

        // Вынес в отдельный метод, для удобства чтения
        List<Order> orders = getOrders();

        // Сумма по группам
        // сначала группирую, и суммирую стоимость
        // потом маппинг в Order (класс подходит, есть имя и цена) и сортировка
        List<Order> unionCast = orders.stream()
                .collect(
                        Collectors.groupingBy(
                                Order::getProduct,
                                Collectors.summingDouble(Order::getCost)))
                .entrySet().stream()
                .map(p-> new Order (p.getKey(), p.getValue()))
                .sorted(Comparator.comparing(Order::getCost).reversed())
                .toList(); // для Java > 16
        System.out.println(unionCast);

        // 3 самых дорогих продукта
        // сначала сортировка в естественном порядке для double, а потом реверс
        // ну и ограничимся первыми 3ремя
        List<Order> first3MaxCast = orders.stream()
                .sorted(Comparator.comparing(Order :: getCost).reversed())
                .limit(3)
                .toList();
        System.out.println(first3MaxCast);
        // Сумма трёх дорогих продуктов
        // маппинг в double и сумма
        System.out.println(first3MaxCast.stream().mapToDouble(Order::getCost).sum());
    }

    static List<Order> getOrders(){
        return List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );
    }
}

class Order {
    private String product;
    private double cost;

    public Order(String product, double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public double getCost() {
        return cost;
    }

    @Override
    public String toString(){
        return String.format("%s: $%.2f",product ,cost);
    }
}
