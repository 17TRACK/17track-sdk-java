package net.api17track.sdk;

/** Reason automatic tracking stopped (Expired, ByRequest, or InvalidCarrier). */
public enum TrackListItemStopTrackReason implements Json.JsonEnum {
  EXPIRED("Expired"),
  BY_REQUEST("ByRequest"),
  INVALID_CARRIER("InvalidCarrier");

  private final String value;

  TrackListItemStopTrackReason(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListItemStopTrackReason fromValue(String value) {
    for (TrackListItemStopTrackReason item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListItemStopTrackReason value: " + value);
  }

  public static TrackListItemStopTrackReason fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
