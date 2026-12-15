

import java.util.Objects;

public final class LabelFormatter {
    private LabelFormatter() {}

    public static String format(Label template, Shipment shipment) {
        Objects.requireNonNull(template);
        Objects.requireNonNull(shipment);
        if (!template.trackingRule().matcher(shipment.trackingNumber()).matches()) {
            throw new IllegalArgumentException("Invalid tracking number: " + shipment.trackingNumber());
        }
        return "%dx%d mm | %s | %s".formatted(
                template.widthMm(), template.heightMm(), shipment.recipient(), shipment.trackingNumber());
    }
}
