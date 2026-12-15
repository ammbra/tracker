import java.lang.LazyConstant;
import java.time.ZoneId;
import java.util.Map;
import java.util.Objects;

public final class WarehouseCatalog {
    private static final LazyConstant<WarehouseCatalog> CATALOG =
            LazyConstant.of(WarehouseCatalog::new);

    private final Map<String, ZoneId> zones = Map.of(
            "AMS", ZoneId.of("Europe/Amsterdam"), "NYC", ZoneId.of("America/New_York"));

    private WarehouseCatalog() {}

    public static WarehouseCatalog catalog() {
        return CATALOG.get();
    }

    public ZoneId zoneFor(String warehouse) {
        ZoneId zone = zones.get(Objects.requireNonNull(warehouse));
        if (zone == null) {
            throw new IllegalArgumentException("Unknown warehouse: " + warehouse);
        }
        return zone;
    }
}
