package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RegisterResponseData implements Json.JsonSerializable {
  private List<AcceptedItem> accepted;
  private List<RejectedItem> rejected;

  public List<AcceptedItem> accepted() {
    return accepted;
  }

  public List<RejectedItem> rejected() {
    return rejected;
  }

  public static RegisterResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RegisterResponseData out = new RegisterResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> AcceptedItem.fromJson(__e));
    out.rejected = Json.mapList(map.get("rejected"), __e -> RejectedItem.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (accepted != null) {
      map.put("accepted", accepted);
    }
    if (rejected != null) {
      map.put("rejected", rejected);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RegisterResponseData instance = new RegisterResponseData();

    public Builder accepted(List<AcceptedItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<RejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public RegisterResponseData build() {
      return instance;
    }
  }
}
