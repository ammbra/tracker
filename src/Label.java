import java.util.Objects;
import java.util.regex.Pattern;

public record Label(int widthMm, int heightMm, Pattern trackingRule) {
    public Label {
        Objects.requireNonNull(trackingRule);
        if (widthMm <= 0 || heightMm <= 0) {
            throw new IllegalArgumentException("Label dimensions must be positive");
        }
    }
}
