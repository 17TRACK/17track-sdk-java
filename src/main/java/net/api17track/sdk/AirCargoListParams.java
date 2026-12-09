package net.api17track.sdk;

import java.util.Optional;

/** Parameters for list: Query registered Air Waybills (1 page per call, 40 records per page) filtered by number, airline ICAO code, package status, auto-tracking status, push status, and timestamps. Does not initiate a new airline fetch. */
public final class AirCargoListParams {
  private final String number;
  private final String icao;
  private final String registerTimeFrom;
  private final String registerTimeTo;
  private final String trackTimeFrom;
  private final String trackTimeTo;
  private final TrackListQueryTrackingStatus trackingStatus;
  private final String pushTimeFrom;
  private final String pushTimeTo;
  private final TrackListQueryPushStatus pushStatus;
  private final String stopTrackTimeFrom;
  private final String stopTrackTimeTo;
  private final AwbTrackListQueryPackageStatus packageStatus;
  private final TrackListQueryOrderBy orderBy;
  private final Long pageNo;

  private AirCargoListParams(Builder builder) {
    this.number = builder.number;
    this.icao = builder.icao;
    this.registerTimeFrom = builder.registerTimeFrom;
    this.registerTimeTo = builder.registerTimeTo;
    this.trackTimeFrom = builder.trackTimeFrom;
    this.trackTimeTo = builder.trackTimeTo;
    this.trackingStatus = builder.trackingStatus;
    this.pushTimeFrom = builder.pushTimeFrom;
    this.pushTimeTo = builder.pushTimeTo;
    this.pushStatus = builder.pushStatus;
    this.stopTrackTimeFrom = builder.stopTrackTimeFrom;
    this.stopTrackTimeTo = builder.stopTrackTimeTo;
    this.packageStatus = builder.packageStatus;
    this.orderBy = builder.orderBy;
    this.pageNo = builder.pageNo;
  }

  public static Builder builder() {
    return new Builder();
  }

  public Optional<String> number() {
    return Optional.ofNullable(number);
  }

  public Optional<String> icao() {
    return Optional.ofNullable(icao);
  }

  public Optional<String> registerTimeFrom() {
    return Optional.ofNullable(registerTimeFrom);
  }

  public Optional<String> registerTimeTo() {
    return Optional.ofNullable(registerTimeTo);
  }

  public Optional<String> trackTimeFrom() {
    return Optional.ofNullable(trackTimeFrom);
  }

  public Optional<String> trackTimeTo() {
    return Optional.ofNullable(trackTimeTo);
  }

  public Optional<TrackListQueryTrackingStatus> trackingStatus() {
    return Optional.ofNullable(trackingStatus);
  }

  public Optional<String> pushTimeFrom() {
    return Optional.ofNullable(pushTimeFrom);
  }

  public Optional<String> pushTimeTo() {
    return Optional.ofNullable(pushTimeTo);
  }

  public Optional<TrackListQueryPushStatus> pushStatus() {
    return Optional.ofNullable(pushStatus);
  }

  public Optional<String> stopTrackTimeFrom() {
    return Optional.ofNullable(stopTrackTimeFrom);
  }

  public Optional<String> stopTrackTimeTo() {
    return Optional.ofNullable(stopTrackTimeTo);
  }

  public Optional<AwbTrackListQueryPackageStatus> packageStatus() {
    return Optional.ofNullable(packageStatus);
  }

  public Optional<TrackListQueryOrderBy> orderBy() {
    return Optional.ofNullable(orderBy);
  }

  public Optional<Long> pageNo() {
    return Optional.ofNullable(pageNo);
  }

  public static final class Builder {
    private String number;
    private String icao;
    private String registerTimeFrom;
    private String registerTimeTo;
    private String trackTimeFrom;
    private String trackTimeTo;
    private TrackListQueryTrackingStatus trackingStatus;
    private String pushTimeFrom;
    private String pushTimeTo;
    private TrackListQueryPushStatus pushStatus;
    private String stopTrackTimeFrom;
    private String stopTrackTimeTo;
    private AwbTrackListQueryPackageStatus packageStatus;
    private TrackListQueryOrderBy orderBy;
    private Long pageNo;

    public Builder number(String number) {
      this.number = number;
      return this;
    }

    public Builder icao(String icao) {
      this.icao = icao;
      return this;
    }

    public Builder registerTimeFrom(String registerTimeFrom) {
      this.registerTimeFrom = registerTimeFrom;
      return this;
    }

    public Builder registerTimeTo(String registerTimeTo) {
      this.registerTimeTo = registerTimeTo;
      return this;
    }

    public Builder trackTimeFrom(String trackTimeFrom) {
      this.trackTimeFrom = trackTimeFrom;
      return this;
    }

    public Builder trackTimeTo(String trackTimeTo) {
      this.trackTimeTo = trackTimeTo;
      return this;
    }

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      this.trackingStatus = trackingStatus;
      return this;
    }

    public Builder pushTimeFrom(String pushTimeFrom) {
      this.pushTimeFrom = pushTimeFrom;
      return this;
    }

    public Builder pushTimeTo(String pushTimeTo) {
      this.pushTimeTo = pushTimeTo;
      return this;
    }

    public Builder pushStatus(TrackListQueryPushStatus pushStatus) {
      this.pushStatus = pushStatus;
      return this;
    }

    public Builder stopTrackTimeFrom(String stopTrackTimeFrom) {
      this.stopTrackTimeFrom = stopTrackTimeFrom;
      return this;
    }

    public Builder stopTrackTimeTo(String stopTrackTimeTo) {
      this.stopTrackTimeTo = stopTrackTimeTo;
      return this;
    }

    public Builder packageStatus(AwbTrackListQueryPackageStatus packageStatus) {
      this.packageStatus = packageStatus;
      return this;
    }

    public Builder orderBy(TrackListQueryOrderBy orderBy) {
      this.orderBy = orderBy;
      return this;
    }

    public Builder pageNo(Long pageNo) {
      this.pageNo = pageNo;
      return this;
    }

    public AirCargoListParams build() {
      return new AirCargoListParams(this);
    }
  }
}
