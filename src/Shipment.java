

import java.util.Objects;

public record Shipment(Carrier carrier, String trackingNumber, String recipient) {
    public Shipment {
        Objects.requireNonNull(carrier);
        Objects.requireNonNull(trackingNumber);
        Objects.requireNonNull(recipient);
    }
}
