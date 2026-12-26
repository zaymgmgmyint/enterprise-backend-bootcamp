package streams;

public record Order(String id, int total, OrderStatus status) {
}
