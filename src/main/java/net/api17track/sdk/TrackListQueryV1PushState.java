package net.api17track.sdk;

/** Push status: 0 = Not pushed, 1 = Success, 2 = Failure. */
public enum TrackListQueryV1PushState implements Json.JsonEnum {
  _0(0),
  _1(1),
  _2(2);

  private final long value;

  TrackListQueryV1PushState(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryV1PushState fromValue(long value) {
    for (TrackListQueryV1PushState item : values()) {
      if (item.value == value) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryV1PushState value: " + value);
  }

  public static TrackListQueryV1PushState fromJson(Object json) {
    return json == null ? null : fromValue(Json.asLong(json));
  }
}
