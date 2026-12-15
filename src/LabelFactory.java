import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;

public final class LabelFactory {
    private LabelFactory() {}

    public static Map<Carrier, Label> forCarriers(Function<Carrier, Label> load) {
        Objects.requireNonNull(load);
        return Map.ofLazy(Set.of(Carrier.values()), load);
    }

    static Label load(Carrier carrier) {
        Objects.requireNonNull(carrier);
        return switch (carrier) {
            case ECONOMY_POST -> new Label(100, 150, Pattern.compile("EP[0-9]{10}"));
            case EXPRESS_LOAD -> new Label(104, 160, Pattern.compile("XL[0-9]{12}"));
        };
    }
}
