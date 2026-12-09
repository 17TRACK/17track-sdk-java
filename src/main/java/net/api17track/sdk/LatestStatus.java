package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Latest standardized package status and sub-status. */
public final class LatestStatus implements Json.JsonSerializable {
  private LatestStatusStatus status;
  private LatestStatusSubStatus subStatus;
  private String subStatusDescr;

  public LatestStatusStatus status() {
    return status;
  }

  public LatestStatusSubStatus subStatus() {
    return subStatus;
  }

  public String subStatusDescr() {
    return subStatusDescr;
  }

  public static LatestStatus fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    LatestStatus out = new LatestStatus();
    out.status = LatestStatusStatus.fromJson(map.get("status"));
    out.subStatus = LatestStatusSubStatus.fromJson(map.get("sub_status"));
    out.subStatusDescr = Json.asString(map.get("sub_status_descr"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (status != null) {
      map.put("status", status);
    }
    if (subStatus != null) {
      map.put("sub_status", subStatus);
    }
    if (subStatusDescr != null) {
      map.put("sub_status_descr", subStatusDescr);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final LatestStatus instance = new LatestStatus();

    public Builder status(LatestStatusStatus status) {
      instance.status = status;
      return this;
    }

    public Builder subStatus(LatestStatusSubStatus subStatus) {
      instance.subStatus = subStatus;
      return this;
    }

    public Builder subStatusDescr(String subStatusDescr) {
      instance.subStatusDescr = subStatusDescr;
      return this;
    }

    public LatestStatus build() {
      return instance;
    }
  }
}
