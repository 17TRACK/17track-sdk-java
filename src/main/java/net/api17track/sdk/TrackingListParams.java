package net.api17track.sdk;

import java.util.Optional;

/** Parameters for list: Query registered tracking numbers filtered by number list (up to 200 comma-separated), carrier, upload source, package status, tracking status, push status, and UTC time windows. Returns 1 page of up to 40 records; does not initiate a carrier fetch. */
public final class TrackingListParams {
  private final String number;
  private final Long carrier;
  private final TrackListQueryDataOrigin dataOrigin;
  private final LatestStatusStatus packageStatus;
  private final String registerTimeFrom;
  private final String registerTimeTo;
  private final TrackListQueryTrackingStatus trackingStatus;
  private final Boolean syncStatus;
  private final String trackTimeFrom;
  private final String trackTimeTo;
  private final String pushTimeFrom;
  private final String pushTimeTo;
  private final TrackListQueryPushStatus pushStatus;
  private final Long pushStatusCode;
  private final String stopTrackTimeFrom;
  private final String stopTrackTimeTo;
  private final Long pageNo;
  private final TrackListQueryOrderBy orderBy;

  private TrackingListParams(Builder builder) {
    this.number = builder.number;
    this.carrier = builder.carrier;
    this.dataOrigin = builder.dataOrigin;
    this.packageStatus = builder.packageStatus;
    this.registerTimeFrom = builder.registerTimeFrom;
    this.registerTimeTo = builder.registerTimeTo;
    this.trackingStatus = builder.trackingStatus;
    this.syncStatus = builder.syncStatus;
    this.trackTimeFrom = builder.trackTimeFrom;
    this.trackTimeTo = builder.trackTimeTo;
    this.pushTimeFrom = builder.pushTimeFrom;
    this.pushTimeTo = builder.pushTimeTo;
    this.pushStatus = builder.pushStatus;
    this.pushStatusCode = builder.pushStatusCode;
    this.stopTrackTimeFrom = builder.stopTrackTimeFrom;
    this.stopTrackTimeTo = builder.stopTrackTimeTo;
    this.pageNo = builder.pageNo;
    this.orderBy = builder.orderBy;
  }

  public static Builder builder() {
    return new Builder();
  }

  public Optional<String> number() {
    return Optional.ofNullable(number);
  }

  public Optional<Long> carrier() {
    return Optional.ofNullable(carrier);
  }

  public Optional<TrackListQueryDataOrigin> dataOrigin() {
    return Optional.ofNullable(dataOrigin);
  }

  public Optional<LatestStatusStatus> packageStatus() {
    return Optional.ofNullable(packageStatus);
  }

  public Optional<String> registerTimeFrom() {
    return Optional.ofNullable(registerTimeFrom);
  }

  public Optional<String> registerTimeTo() {
    return Optional.ofNullable(registerTimeTo);
  }

  public Optional<TrackListQueryTrackingStatus> trackingStatus() {
    return Optional.ofNullable(trackingStatus);
  }

  public Optional<Boolean> syncStatus() {
    return Optional.ofNullable(syncStatus);
  }

  public Optional<String> trackTimeFrom() {
    return Optional.ofNullable(trackTimeFrom);
  }

  public Optional<String> trackTimeTo() {
    return Optional.ofNullable(trackTimeTo);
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

  public Optional<Long> pushStatusCode() {
    return Optional.ofNullable(pushStatusCode);
  }

  public Optional<String> stopTrackTimeFrom() {
    return Optional.ofNullable(stopTrackTimeFrom);
  }

  public Optional<String> stopTrackTimeTo() {
    return Optional.ofNullable(stopTrackTimeTo);
  }

  public Optional<Long> pageNo() {
    return Optional.ofNullable(pageNo);
  }

  public Optional<TrackListQueryOrderBy> orderBy() {
    return Optional.ofNullable(orderBy);
  }

  public static final class Builder {
    private String number;
    private Long carrier;
    private TrackListQueryDataOrigin dataOrigin;
    private LatestStatusStatus packageStatus;
    private String registerTimeFrom;
    private String registerTimeTo;
    private TrackListQueryTrackingStatus trackingStatus;
    private Boolean syncStatus;
    private String trackTimeFrom;
    private String trackTimeTo;
    private String pushTimeFrom;
    private String pushTimeTo;
    private TrackListQueryPushStatus pushStatus;
    private Long pushStatusCode;
    private String stopTrackTimeFrom;
    private String stopTrackTimeTo;
    private Long pageNo;
    private TrackListQueryOrderBy orderBy;

    public Builder number(String number) {
      this.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      this.carrier = carrier;
      return this;
    }

    public Builder dataOrigin(TrackListQueryDataOrigin dataOrigin) {
      this.dataOrigin = dataOrigin;
      return this;
    }

    public Builder packageStatus(LatestStatusStatus packageStatus) {
      this.packageStatus = packageStatus;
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

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      this.trackingStatus = trackingStatus;
      return this;
    }

    public Builder syncStatus(Boolean syncStatus) {
      this.syncStatus = syncStatus;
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

    public Builder pushStatusCode(Long pushStatusCode) {
      this.pushStatusCode = pushStatusCode;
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

    public Builder pageNo(Long pageNo) {
      this.pageNo = pageNo;
      return this;
    }

    public Builder orderBy(TrackListQueryOrderBy orderBy) {
      this.orderBy = orderBy;
      return this;
    }

    public TrackingListParams build() {
      return new TrackingListParams(this);
    }
  }
}
