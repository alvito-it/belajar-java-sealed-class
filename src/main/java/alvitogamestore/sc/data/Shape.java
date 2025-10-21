package alvitogamestore.sc.data;

public sealed interface Shape permits Circle, Rectangle, Triangle {
    Long area();
}
