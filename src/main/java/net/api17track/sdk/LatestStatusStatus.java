package net.api17track.sdk;

/** Standardized main package status (9 enum values). */
public enum LatestStatusStatus implements Json.JsonEnum {
  NOT_FOUND("NotFound"),
  INFO_RECEIVED("InfoReceived"),
  IN_TRANSIT("InTransit"),
  EXPIRED("Expired"),
  AVAILABLE_FOR_PICKUP("AvailableForPickup"),
  OUT_FOR_DELIVERY("OutForDelivery"),
  DELIVERY_FAILURE("DeliveryFailure"),
  DELIVERED("Delivered"),
  EXCEPTION("Exception");

  private final String value;

  LatestStatusStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static LatestStatusStatus fromValue(String value) {
    for (LatestStatusStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown LatestStatusStatus value: " + value);
  }

  public static LatestStatusStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
