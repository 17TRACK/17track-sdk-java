package net.api17track.sdk;

/** Key time type: STD, STA, ETD, ETA, ATD, ATA, UTD, or UTA. */
public enum AwbFlightTimestampDateType implements Json.JsonEnum {
  STD("STD"),
  STA("STA"),
  ETD("ETD"),
  ETA("ETA"),
  ATD("ATD"),
  ATA("ATA"),
  UTD("UTD"),
  UTA("UTA");

  private final String value;

  AwbFlightTimestampDateType(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static AwbFlightTimestampDateType fromValue(String value) {
    for (AwbFlightTimestampDateType item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown AwbFlightTimestampDateType value: " + value);
  }

  public static AwbFlightTimestampDateType fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
