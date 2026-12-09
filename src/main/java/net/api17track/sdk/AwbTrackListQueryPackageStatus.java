package net.api17track.sdk;

/** Air Waybill main status (7 enum values). */
public enum AwbTrackListQueryPackageStatus implements Json.JsonEnum {
  NOT_FOUND("NotFound"),
  BOOKED("Booked"),
  RECEIVED("Received"),
  IN_TRANSIT("InTransit"),
  ARRIVED("Arrived"),
  NOTIFIED("Notified"),
  DELIVERED("Delivered");

  private final String value;

  AwbTrackListQueryPackageStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static AwbTrackListQueryPackageStatus fromValue(String value) {
    for (AwbTrackListQueryPackageStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown AwbTrackListQueryPackageStatus value: " + value);
  }

  public static AwbTrackListQueryPackageStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
