package net.api17track.sdk;

/** Legacy integer package status (0=NotFound, 10=InTransit, 20=Expired, 30=PickUp, 35=Undelivered, 40=Delivered, 50=Alert). */
public enum TrackInfoResponseV1DataAcceptedItemTrackE implements Json.JsonEnum {
  _0(0),
  _10(10),
  _20(20),
  _30(30),
  _35(35),
  _40(40),
  _50(50);

  private final long value;

  TrackInfoResponseV1DataAcceptedItemTrackE(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackInfoResponseV1DataAcceptedItemTrackE fromValue(long value) {
    for (TrackInfoResponseV1DataAcceptedItemTrackE item : values()) {
      if (item.value == value) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackInfoResponseV1DataAcceptedItemTrackE value: " + value);
  }

  public static TrackInfoResponseV1DataAcceptedItemTrackE fromJson(Object json) {
    return json == null ? null : fromValue(Json.asLong(json));
  }
}
