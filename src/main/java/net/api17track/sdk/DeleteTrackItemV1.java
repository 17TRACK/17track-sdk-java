package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class DeleteTrackItemV1 implements Json.JsonSerializable {
  private String number;
  private Long carrier;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public static DeleteTrackItemV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    DeleteTrackItemV1 out = new DeleteTrackItemV1();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    map.put("carrier", carrier);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final DeleteTrackItemV1 instance = new DeleteTrackItemV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public DeleteTrackItemV1 build() {
      return instance;
    }
  }
}
