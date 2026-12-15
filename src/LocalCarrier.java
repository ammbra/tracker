import java.time.LocalDate;
import java.util.Objects;

public final class LocalCarrier implements CarrierService {
    public LocalDate deliveryEstimate(String trackingNumber, LocalDate dispatchDate) {
        Objects.requireNonNull(trackingNumber);
        Objects.requireNonNull(dispatchDate);
        return dispatchDate.plusDays(3);
    }

    public String trackingStatus(String trackingNumber) {
        Objects.requireNonNull(trackingNumber);
        return "Accepted";
    }
}
