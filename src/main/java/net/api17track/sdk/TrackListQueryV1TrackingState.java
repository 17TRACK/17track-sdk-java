package net.api17track.sdk;

/** Tracking status: 1 = Automatic tracking, 0 = Tracking stopped. */
public enum TrackListQueryV1TrackingState implements Json.JsonEnum {
  _0(0),
  _1(1);

  private final long value;

  TrackListQueryV1TrackingState(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryV1TrackingState fromValue(long value) {
    for (TrackListQueryV1TrackingState item : values()) {
      if (item.value == value) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryV1TrackingState value: " + value);
  }

  public static TrackListQueryV1TrackingState fromJson(Object json) {
    return json == null ? null : fromValue(Json.asLong(json));
  }
}
