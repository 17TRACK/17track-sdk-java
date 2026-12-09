package net.api17track.sdk;

import java.util.Optional;

/** Parameters for list: Search registered tracking numbers in v1 by carrier, integer package_state, push_state, tracking_state, and UTC time windows. Returns compact keys (`w1`, `w2`, `b`, `c`, `e`, `rt`, `tt`, `pt`, `ps`, `st`, `sr`, `ir`, `ts`, `mc`, `tag`). */
public final class TrackingListParams {
  private final String number;
  private final Long carrier;
  private final String registerTimeFrom;
  private final String registerTimeTo;
  private final String trackingTimeFrom;
  private final String trackingTimeTo;
  private final String pushTimeFrom;
  private final String pushTimeTo;
  private final TrackListQueryV1PushState pushState;
  private final String stopTimeFrom;
  private final String stopTimeTo;
  private final TrackInfoResponseV1DataAcceptedItemTrackE packageState;
  private final TrackListQueryV1TrackingState trackingState;
  private final Long pageNo;

  private TrackingListParams(Builder builder) {
    this.number = builder.number;
    this.carrier = builder.carrier;
    this.registerTimeFrom = builder.registerTimeFrom;
    this.registerTimeTo = builder.registerTimeTo;
    this.trackingTimeFrom = builder.trackingTimeFrom;
    this.trackingTimeTo = builder.trackingTimeTo;
    this.pushTimeFrom = builder.pushTimeFrom;
    this.pushTimeTo = builder.pushTimeTo;
    this.pushState = builder.pushState;
    this.stopTimeFrom = builder.stopTimeFrom;
    this.stopTimeTo = builder.stopTimeTo;
    this.packageState = builder.packageState;
    this.trackingState = builder.trackingState;
    this.pageNo = builder.pageNo;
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

  public Optional<String> registerTimeFrom() {
    return Optional.ofNullable(registerTimeFrom);
  }

  public Optional<String> registerTimeTo() {
    return Optional.ofNullable(registerTimeTo);
  }

  public Optional<String> trackingTimeFrom() {
    return Optional.ofNullable(trackingTimeFrom);
  }

  public Optional<String> trackingTimeTo() {
    return Optional.ofNullable(trackingTimeTo);
  }

  public Optional<String> pushTimeFrom() {
    return Optional.ofNullable(pushTimeFrom);
  }

  public Optional<String> pushTimeTo() {
    return Optional.ofNullable(pushTimeTo);
  }

  public Optional<TrackListQueryV1PushState> pushState() {
    return Optional.ofNullable(pushState);
  }

  public Optional<String> stopTimeFrom() {
    return Optional.ofNullable(stopTimeFrom);
  }

  public Optional<String> stopTimeTo() {
    return Optional.ofNullable(stopTimeTo);
  }

  public Optional<TrackInfoResponseV1DataAcceptedItemTrackE> packageState() {
    return Optional.ofNullable(packageState);
  }

  public Optional<TrackListQueryV1TrackingState> trackingState() {
    return Optional.ofNullable(trackingState);
  }

  public Optional<Long> pageNo() {
    return Optional.ofNullable(pageNo);
  }

  public static final class Builder {
    private String number;
    private Long carrier;
    private String registerTimeFrom;
    private String registerTimeTo;
    private String trackingTimeFrom;
    private String trackingTimeTo;
    private String pushTimeFrom;
    private String pushTimeTo;
    private TrackListQueryV1PushState pushState;
    private String stopTimeFrom;
    private String stopTimeTo;
    private TrackInfoResponseV1DataAcceptedItemTrackE packageState;
    private TrackListQueryV1TrackingState trackingState;
    private Long pageNo;

    public Builder number(String number) {
      this.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      this.carrier = carrier;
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

    public Builder trackingTimeFrom(String trackingTimeFrom) {
      this.trackingTimeFrom = trackingTimeFrom;
      return this;
    }

    public Builder trackingTimeTo(String trackingTimeTo) {
      this.trackingTimeTo = trackingTimeTo;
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

    public Builder pushState(TrackListQueryV1PushState pushState) {
      this.pushState = pushState;
      return this;
    }

    public Builder stopTimeFrom(String stopTimeFrom) {
      this.stopTimeFrom = stopTimeFrom;
      return this;
    }

    public Builder stopTimeTo(String stopTimeTo) {
      this.stopTimeTo = stopTimeTo;
      return this;
    }

    public Builder packageState(TrackInfoResponseV1DataAcceptedItemTrackE packageState) {
      this.packageState = packageState;
      return this;
    }

    public Builder trackingState(TrackListQueryV1TrackingState trackingState) {
      this.trackingState = trackingState;
      return this;
    }

    public Builder pageNo(Long pageNo) {
      this.pageNo = pageNo;
      return this;
    }

    public TrackingListParams build() {
      return new TrackingListParams(this);
    }
  }
}
