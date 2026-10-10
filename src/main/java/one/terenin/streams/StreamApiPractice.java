package one.terenin.streams;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class StreamApiPractice {

    public enum Status { NEW, PROCESSING, DELIVERED, CANCELLED }

    public record Item(String name, double price, String category) {}

    public record Order(
            Long id,
            String customerName,
            Status status,
            LocalDate orderDate,
            List<Item> items,
            double totalAmount
    ) {}


    public static void main(String[] args) {
        List<Order> orders = getSampleOrders();

        List<Order> deliveredImperative = new ArrayList<>();
        for (Order o : orders) {
            if (o.status() == Status.DELIVERED) {
                deliveredImperative.add(o);
            }
        }

        List<Order> deliveredFunctional = orders.stream()
                .filter(order -> order.status == Status.DELIVERED)
                .collect(Collectors.toList());

        List<String> customerNamesImperative = new ArrayList<>();
        for (Order o : orders) {
            customerNamesImperative.add(o.customerName());
        }

        List<String> customerNamesFunctional = orders.stream().map(order -> order.customerName).toList();

        Set<Item> allItemsImperative = new HashSet<>();
        for (Order o : orders) {
            allItemsImperative.addAll(o.items());
        }

        List<Item> allItemsFunctional = orders.stream().flatMap(order -> order.items.stream()).toList();

        List<Order> sortedOrdersImperative = new ArrayList<>(orders);
        sortedOrdersImperative.sort((o1, o2) -> Double.compare(o2.totalAmount(), o1.totalAmount()));

        List<Order> sortedOrdersFunctional = orders.stream().sorted((o1, o2) -> Double.compare(o1.totalAmount(), o2.totalAmount())).toList();

        Order annaDeliveredImperative = null;
        for (Order o : orders) {
            if ("Анна".equals(o.customerName()) && o.status() == Status.DELIVERED) {
                annaDeliveredImperative = o;
                break;
            }
        }

        // box -> order
        // box -> have order || have NO order
        Optional<Order> annaDeliveredFunctional = orders.stream()
                .filter(it -> "Анна".equals(it.customerName))
                .filter(it ->  it.status == Status.DELIVERED)
                .findFirst();


        boolean hasCancelledImperative = false;
        for (Order o : orders) {
            if (o.status() == Status.CANCELLED) {
                hasCancelledImperative = true;
                break;
            }
        }


        boolean hasCancelledFunctional = orders.stream().anyMatch(order -> order.status == Status.CANCELLED);
        System.out.println(hasCancelledImperative == hasCancelledFunctional);

        long count2024Imperative = 0;
        for (Order o : orders) {
            if (o.orderDate().getYear() == 2024) {
                count2024Imperative++;
            }
        }

        long count = orders.stream().filter(o -> o.orderDate().getYear() == 2024).count();
        System.out.println(count == count2024Imperative);


        Order minOrderImperative = orders.isEmpty() ? null : orders.get(0);
        for (Order o : orders) {
            if (o.totalAmount() < minOrderImperative.totalAmount()) {
                minOrderImperative = o;
            }
        }

        orders.stream().sorted(Comparator.comparingDouble(Order::totalAmount)).limit(1).findFirst().orElse(null);


        double totalDeliveredAmountImperative = 0.0;
        for (Order o : orders) {
            if (o.status() == Status.DELIVERED) {
                totalDeliveredAmountImperative += o.totalAmount();
            }
        }

        Optional<Double> reduce = orders.stream()
                .filter(order -> order.status == Status.DELIVERED)
                .map(order -> order.totalAmount)
                .reduce((acc, x) -> acc + x);
        System.out.println(reduce.get() == totalDeliveredAmountImperative);


        Map<Status, List<Order>> ordersByStatusImperative = new HashMap<>();
        for (Order o : orders) {
            ordersByStatusImperative.computeIfAbsent(o.status(), k -> new ArrayList<>()).add(o);
        }

        Map<Status, ArrayList> statusArrayListMap = orders.stream().collect(Collectors.toMap(
                k -> k.status(),
                v -> new ArrayList(List.of(v)),
                (prev, next) -> {
                    prev.addAll(next);
                    return prev;
                }
        ));

        System.out.println(statusArrayListMap);

        Map<Status, List<Order>> collect = orders.stream().collect(Collectors.groupingBy(order -> order.status));

        System.out.println(collect);
    }

    private static List<Order> getSampleOrders() {
        Item phone = new Item("Смартфон", 45000, "Электроника");
        Item laptop = new Item("Ноутбук", 85000, "Электроника");
        Item book = new Item("Книга Java", 1500, "Книги");
        Item headphones = new Item("Наушники", 7000, "Электроника");
        Item coffee = new Item("Кофеварка", 12000, "Бытовая техника");

        return List.of(
                new Order(1L, "Иван", Status.DELIVERED, LocalDate.of(2024, 1, 15), List.of(phone, headphones), 52000.0),
                new Order(2L, "Анна", Status.DELIVERED, LocalDate.of(2024, 2, 10), List.of(book), 1500.0),
                new Order(3L, "Иван", Status.PROCESSING, LocalDate.of(2024, 3, 5), List.of(laptop), 85000.0),
                new Order(4L, "Ольга", Status.CANCELLED, LocalDate.of(2023, 11, 20), List.of(coffee), 12000.0),
                new Order(5L, "Анна", Status.NEW, LocalDate.of(2024, 3, 12), List.of(phone, book), 46500.0),
                new Order(6L, "Пётр", Status.DELIVERED, LocalDate.of(2023, 12, 1), List.of(headphones), 7000.0)
        );
    }
}

/*        Predicate<String> notNullPredicate = string -> string != null;
        System.out.println(notNullPredicate.test(""));
        System.out.println(notNullPredicate.test(null));
        // true/false

        Supplier<String> mySupplier = () -> Instant.now().toString();
        System.out.println(mySupplier.get());
        // return something, without any consumption

        Consumer<Object> sout = string -> {
            System.out.println(string);
        };
        sout.accept("any line");

        Function<String, Integer> counterFunction = input -> {
            if (input == null) return null;
            return input.toCharArray().length;
        };
        sout.accept(counterFunction.apply("line"));
        sout.accept(counterFunction.apply(null));*/