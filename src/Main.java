import java.time.Instant;
import java.util.ArrayList;

private static final int ARGUMENTS_PER_SHIPMENT = 3;

void main(String[] args) {
    if (args.length % ARGUMENTS_PER_SHIPMENT != 0) {
        throw new IllegalArgumentException(
                "Please provide arguments following this pattern [<carrier> <tracking-number> <recipient>]...");
    }

    var shipments = new ArrayList<Shipment>(args.length / ARGUMENTS_PER_SHIPMENT);
    for (int offset = 0; offset < args.length; offset += ARGUMENTS_PER_SHIPMENT) {
        var parsedShipment = new Shipment(Carrier.valueOf(args[offset]), args[offset + 1], args[offset + 2]);
        shipments.add(parsedShipment);
    }
    var service = new DeliveryService(WarehouseCatalog.catalog(),
                new CarrierProxy(LocalCarrier::new), LabelFactory.forCarriers(LabelFactory::load));

    var time = Instant.parse("2026-12-16T12:00:00Z");
    boolean showTracking = true;
    for (var shipment : shipments) {
        IO.println(service.dispatch("AMS", time, shipment));
        if (showTracking) {
            IO.println(service.trackingStatus(shipment));
            IO.println(service.trackingStatus(shipment));
            showTracking = false;
        }
    }
}
