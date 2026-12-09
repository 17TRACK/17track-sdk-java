package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AirCargoService {
  private final Transport transport;

  AirCargoService(Transport transport) {
    this.transport = transport;
  }

  /** Query registered Air Waybills (1 page per call, 40 records per page) filtered by number, airline ICAO code, package status, auto-tracking status, push status, and timestamps. Does not initiate a new airline fetch. */
  public AwbTrackListResponse list(AirCargoListParams params) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/gettracklist");
    Map<String, Object> body = new LinkedHashMap<>();
    params.number().ifPresent(value -> body.put("number", value));
    params.icao().ifPresent(value -> body.put("icao", value));
    params.registerTimeFrom().ifPresent(value -> body.put("register_time_from", value));
    params.registerTimeTo().ifPresent(value -> body.put("register_time_to", value));
    params.trackTimeFrom().ifPresent(value -> body.put("track_time_from", value));
    params.trackTimeTo().ifPresent(value -> body.put("track_time_to", value));
    params.trackingStatus().ifPresent(value -> body.put("tracking_status", value));
    params.pushTimeFrom().ifPresent(value -> body.put("push_time_from", value));
    params.pushTimeTo().ifPresent(value -> body.put("push_time_to", value));
    params.pushStatus().ifPresent(value -> body.put("push_status", value));
    params.stopTrackTimeFrom().ifPresent(value -> body.put("stop_track_time_from", value));
    params.stopTrackTimeTo().ifPresent(value -> body.put("stop_track_time_to", value));
    params.packageStatus().ifPresent(value -> body.put("package_status", value));
    params.orderBy().ifPresent(value -> body.put("order_by", value));
    params.pageNo().ifPresent(value -> body.put("page_no", value));
    request.body(body);
    return AwbTrackListResponse.fromJson(transport.execute(request));
  }

  /** Delete up to 40 registered Air Waybill numbers. Deleted waybills stop tracking and no longer trigger push notifications. */
  public AwbBatchResponse delete(List<AwbNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/deletetrack");
    request.body(body);
    return AwbBatchResponse.fromJson(transport.execute(request));
  }

  /** Retrieve complete Air Waybill details including active latest flight, airport routes, basic AWB info, flight transport legs (`std`/`sta`/`etd`/`eta`/`atd`/`ata`/`utd`/`uta`), and airline cargo tracking events for up to 40 AWB numbers. Does not start a new query. */
  public AwbTrackInfoResponse getInfo(List<AwbNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/gettrackinfo");
    request.body(body);
    return AwbTrackInfoResponse.fromJson(transport.execute(request));
  }

  /** Trigger an immediate `AWB_UPDATED` webhook push to your configured endpoint for up to 40 Air Waybill numbers. */
  public AwbBatchResponse push(List<AwbNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/push");
    request.body(body);
    return AwbBatchResponse.fromJson(transport.execute(request));
  }

  /** Register up to 40 Air Waybill numbers (`3 digits + hyphen + 8 digits`, e.g. `172-56846414`) in 17TRACK's automatic tracking system. Airline is resolved automatically from the 3-digit IATA prefix. */
  public AwbBatchResponse register(List<AwbRegisterItem> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/register");
    request.body(body);
    return AwbBatchResponse.fromJson(transport.execute(request));
  }

  /** Reactivate automatic airline tracking for up to 40 stopped Air Waybill numbers. Each waybill can only be reactivated once. */
  public AwbBatchResponse retrack(List<AwbNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/retrack");
    request.body(body);
    return AwbBatchResponse.fromJson(transport.execute(request));
  }

  /** Stop automatic airline tracking and webhook notifications for up to 40 Air Waybill numbers. Stopped waybills can be reactivated once via /retrack. */
  public AwbBatchResponse stop(List<AwbNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/awb/v2/stoptrack");
    request.body(body);
    return AwbBatchResponse.fromJson(transport.execute(request));
  }
}
