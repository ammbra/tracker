import java.lang.LazyConstant;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

public final class CarrierProxy implements CarrierService {
    private final LazyConstant<CarrierService> client;
    private final Map<Estimation, LocalDate> estimates = new HashMap<>();
    private final Map<String, String> statuses = new HashMap<>();

    public CarrierProxy(Supplier<? extends CarrierService> openClient) {
        this.client = LazyConstant.of(Objects.requireNonNull(openClient));
    }

    private record Estimation(String trackingNumber, LocalDate dispatchDate) {
        private Estimation {
                Objects.requireNonNull(trackingNumber);
                Objects.requireNonNull(dispatchDate);
        }
    }

    public synchronized LocalDate deliveryEstimate(String trackingNumber, LocalDate dispatchDate) {
        var request = new Estimation(trackingNumber, dispatchDate);
        return estimates.computeIfAbsent(request,
                key -> client.get().deliveryEstimate(key.trackingNumber(), key.dispatchDate()));
    }

    public synchronized String trackingStatus(String trackingNumber) {
        Objects.requireNonNull(trackingNumber);
        return statuses.computeIfAbsent(trackingNumber, number -> client.get().trackingStatus(number));
    }

    public synchronized void reset() {
        estimates.clear();
        statuses.clear();
    }
}
