package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackListItem implements Json.JsonSerializable {
  private String number;
  private String icao;
  private String origin;
  private String originIata;
  private String destination;
  private String destinationIata;
  private String pieces;
  private String weight;
  private String volume;
  private String isHouseAwb;
  private String registerTime;
  private TrackListQueryTrackingStatus trackingStatus;
  private AwbTrackListQueryPackageStatus packageStatus;
  private String trackTime;
  private String pushTime;
  private String pushStatus;
  private Long pushStatusCode;
  private String stopTrackTime;
  private TrackListItemStopTrackReason stopTrackReason;
  private Boolean isRetracked;
  private String tag;

  public String number() {
    return number;
  }

  public String icao() {
    return icao;
  }

  public String origin() {
    return origin;
  }

  public String originIata() {
    return originIata;
  }

  public String destination() {
    return destination;
  }

  public String destinationIata() {
    return destinationIata;
  }

  public String pieces() {
    return pieces;
  }

  public String weight() {
    return weight;
  }

  public String volume() {
    return volume;
  }

  public String isHouseAwb() {
    return isHouseAwb;
  }

  public String registerTime() {
    return registerTime;
  }

  public TrackListQueryTrackingStatus trackingStatus() {
    return trackingStatus;
  }

  public AwbTrackListQueryPackageStatus packageStatus() {
    return packageStatus;
  }

  public String trackTime() {
    return trackTime;
  }

  public String pushTime() {
    return pushTime;
  }

  public String pushStatus() {
    return pushStatus;
  }

  public Long pushStatusCode() {
    return pushStatusCode;
  }

  public String stopTrackTime() {
    return stopTrackTime;
  }

  public TrackListItemStopTrackReason stopTrackReason() {
    return stopTrackReason;
  }

  public Boolean isRetracked() {
    return isRetracked;
  }

  public String tag() {
    return tag;
  }

  public static AwbTrackListItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackListItem out = new AwbTrackListItem();
    out.number = Json.asString(map.get("number"));
    out.icao = Json.asString(map.get("icao"));
    out.origin = Json.asString(map.get("origin"));
    out.originIata = Json.asString(map.get("origin_iata"));
    out.destination = Json.asString(map.get("destination"));
    out.destinationIata = Json.asString(map.get("destination_iata"));
    out.pieces = Json.asString(map.get("pieces"));
    out.weight = Json.asString(map.get("weight"));
    out.volume = Json.asString(map.get("volume"));
    out.isHouseAwb = Json.asString(map.get("is_house_awb"));
    out.registerTime = Json.asString(map.get("register_time"));
    out.trackingStatus = TrackListQueryTrackingStatus.fromJson(map.get("tracking_status"));
    out.packageStatus = AwbTrackListQueryPackageStatus.fromJson(map.get("package_status"));
    out.trackTime = Json.asString(map.get("track_time"));
    out.pushTime = Json.asString(map.get("push_time"));
    out.pushStatus = Json.asString(map.get("push_status"));
    out.pushStatusCode = Json.asLong(map.get("push_status_code"));
    out.stopTrackTime = Json.asString(map.get("stop_track_time"));
    out.stopTrackReason = TrackListItemStopTrackReason.fromJson(map.get("stop_track_reason"));
    out.isRetracked = Json.asBoolean(map.get("is_retracked"));
    out.tag = Json.asString(map.get("tag"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (icao != null) {
      map.put("icao", icao);
    }
    if (origin != null) {
      map.put("origin", origin);
    }
    if (originIata != null) {
      map.put("origin_iata", originIata);
    }
    if (destination != null) {
      map.put("destination", destination);
    }
    if (destinationIata != null) {
      map.put("destination_iata", destinationIata);
    }
    if (pieces != null) {
      map.put("pieces", pieces);
    }
    if (weight != null) {
      map.put("weight", weight);
    }
    if (volume != null) {
      map.put("volume", volume);
    }
    if (isHouseAwb != null) {
      map.put("is_house_awb", isHouseAwb);
    }
    if (registerTime != null) {
      map.put("register_time", registerTime);
    }
    if (trackingStatus != null) {
      map.put("tracking_status", trackingStatus);
    }
    if (packageStatus != null) {
      map.put("package_status", packageStatus);
    }
    if (trackTime != null) {
      map.put("track_time", trackTime);
    }
    if (pushTime != null) {
      map.put("push_time", pushTime);
    }
    if (pushStatus != null) {
      map.put("push_status", pushStatus);
    }
    if (pushStatusCode != null) {
      map.put("push_status_code", pushStatusCode);
    }
    if (stopTrackTime != null) {
      map.put("stop_track_time", stopTrackTime);
    }
    if (stopTrackReason != null) {
      map.put("stop_track_reason", stopTrackReason);
    }
    if (isRetracked != null) {
      map.put("is_retracked", isRetracked);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackListItem instance = new AwbTrackListItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder icao(String icao) {
      instance.icao = icao;
      return this;
    }

    public Builder origin(String origin) {
      instance.origin = origin;
      return this;
    }

    public Builder originIata(String originIata) {
      instance.originIata = originIata;
      return this;
    }

    public Builder destination(String destination) {
      instance.destination = destination;
      return this;
    }

    public Builder destinationIata(String destinationIata) {
      instance.destinationIata = destinationIata;
      return this;
    }

    public Builder pieces(String pieces) {
      instance.pieces = pieces;
      return this;
    }

    public Builder weight(String weight) {
      instance.weight = weight;
      return this;
    }

    public Builder volume(String volume) {
      instance.volume = volume;
      return this;
    }

    public Builder isHouseAwb(String isHouseAwb) {
      instance.isHouseAwb = isHouseAwb;
      return this;
    }

    public Builder registerTime(String registerTime) {
      instance.registerTime = registerTime;
      return this;
    }

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      instance.trackingStatus = trackingStatus;
      return this;
    }

    public Builder packageStatus(AwbTrackListQueryPackageStatus packageStatus) {
      instance.packageStatus = packageStatus;
      return this;
    }

    public Builder trackTime(String trackTime) {
      instance.trackTime = trackTime;
      return this;
    }

    public Builder pushTime(String pushTime) {
      instance.pushTime = pushTime;
      return this;
    }

    public Builder pushStatus(String pushStatus) {
      instance.pushStatus = pushStatus;
      return this;
    }

    public Builder pushStatusCode(Long pushStatusCode) {
      instance.pushStatusCode = pushStatusCode;
      return this;
    }

    public Builder stopTrackTime(String stopTrackTime) {
      instance.stopTrackTime = stopTrackTime;
      return this;
    }

    public Builder stopTrackReason(TrackListItemStopTrackReason stopTrackReason) {
      instance.stopTrackReason = stopTrackReason;
      return this;
    }

    public Builder isRetracked(Boolean isRetracked) {
      instance.isRetracked = isRetracked;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public AwbTrackListItem build() {
      return instance;
    }
  }
}
