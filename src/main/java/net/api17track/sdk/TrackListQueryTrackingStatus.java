package net.api17track.sdk;

/** Filter by automatic tracking state (Tracking or Stopped). */
public enum TrackListQueryTrackingStatus implements Json.JsonEnum {
  TRACKING("Tracking"),
  STOPPED("Stopped");

  private final String value;

  TrackListQueryTrackingStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryTrackingStatus fromValue(String value) {
    for (TrackListQueryTrackingStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryTrackingStatus value: " + value);
  }

  public static TrackListQueryTrackingStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
