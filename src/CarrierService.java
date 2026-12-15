import java.time.LocalDate;

public interface CarrierService {
    LocalDate deliveryEstimate(String trackingNumber, LocalDate dispatchDate);
    String trackingStatus(String trackingNumber);
}
