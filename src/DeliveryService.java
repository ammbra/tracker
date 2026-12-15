import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Map;
import java.util.Objects;

public final class DeliveryService {
    private final WarehouseCatalog warehouse;
    private final CarrierService carrier;
    private final Map<Carrier, Label> templates;

    public DeliveryService(WarehouseCatalog warehouse, CarrierService carrier,
                           Map<Carrier, Label> templates) {
        this.warehouse = Objects.requireNonNull(warehouse);
        this.carrier = Objects.requireNonNull(carrier);
        this.templates = Objects.requireNonNull(templates);
    }

    public record Delivery(String label, ZonedDateTime localTime, LocalDate estimate) {}

    public Delivery dispatch(String warehouse, Instant time, Shipment shipment) {
        Objects.requireNonNull(warehouse);
        Objects.requireNonNull(time);
        Objects.requireNonNull(shipment);
        Label template = templates.get(shipment.carrier());
        String label = LabelFormatter.format(template, shipment);
        var localTime = time.atZone(this.warehouse.zoneFor(warehouse));
        return new Delivery(label, localTime,
                carrier.deliveryEstimate(shipment.trackingNumber(), localTime.toLocalDate()));
    }

    public String trackingStatus(Shipment shipment) {
        return carrier.trackingStatus(Objects.requireNonNull(shipment).trackingNumber());
    }
}
