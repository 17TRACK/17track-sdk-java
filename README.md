<p align="right">
  <strong>English</strong> | <a href="./README.zh-CN.md">简体中文</a>
</p>

# 17TRACK Official Java SDK

[![CI](https://github.com/17TRACK/17track-sdk-java/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/17TRACK/17track-sdk-java/actions/workflows/ci.yml)
[![Version](https://img.shields.io/badge/version-v2.4.0-FF6A00.svg)](https://github.com/17TRACK/17track-sdk-java/releases)
[![API](https://img.shields.io/badge/17TRACK%20API-v2.4%20%2B%20AWB%20v2.0-blue.svg)](https://api.17track.net/en/doc)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](./LICENSE)

Official 17TRACK API SDK for Java 11+ (built-in HttpClient, zero runtime dependencies)

Track global shipments across **3,645+ carriers** worldwide with standardized statuses, milestone timelines, webhooks, real-time queries, and **IATA Air Cargo (AWB) tracking**.

- **API Documentation:** https://api.17track.net/en/doc
- **Current Branch:** `main` — Latest (Tracking API 2.4 + Air Cargo API 2.0)
- **Default Endpoint:** `https://api.17track.net/track/v2.4` (Air Cargo automatically routes to `/awb/v2/*`)
- **Authentication:** Header `17token` (automatically reads `17TRACK_API_KEY` environment variable)

---

## Installation

**Maven (`pom.xml`):**

```xml
<dependency>
  <groupId>net.17track</groupId>
  <artifactId>17track-sdk</artifactId>
  <version>2.4.0</version>
</dependency>
```

**Gradle (`build.gradle.kts`):**

```kotlin
implementation("net.17track:17track-sdk:2.4.0")
```

> **Note:** Maven coordinates are `net.17track:17track-sdk`, while Java source classes live under `net.api17track.sdk` (Java package identifiers cannot start with digits). Uses built-in Java 11+ `java.net.http.HttpClient` with zero runtime dependencies.

---

## Quick Start

```java
import java.util.List;
import net.api17track.sdk.*;

public class Example {
  public static void main(String[] args) {
    Client client = Client.builder()
        .apiKey(System.getenv("17TRACK_API_KEY"))
        .build();

    RegisterResponse reg = client.tracking().register(List.of(
        RegisterItem.builder()
            .number("RR123456789CN")
            .carrier(3011L)
            .tag("ORDER-2026-001")
            .build()
    ));
    System.out.println(reg.data().accepted());

    QuotaResponse quota = client.quota().get();
    System.out.println("Remaining: " + quota.data().quotaRemain());

    // Air Cargo AWB 2.0
    AwbBatchResponse awb = client.airCargo().register(List.of(
        AwbRegisterItem.builder().number("172-56846414").build()
    ));
    System.out.println(awb.data().accepted());

    boolean valid = WebhookVerifier.verify(rawBody, signHeader, System.getenv("17TRACK_API_KEY"));
  }
}
```

---

## Important API Notes

- **`cacheLevel` is an integer** on `/getRealTimeTrackInfo`: `0` = Standard (3h cache, default, 1 quota), `1` = Instant (live carrier fetch, 10 quotas).
- **Date filter format on `/gettracklist`**: pass UTC timestamps **without** trailing `Z` (accepted formats: `yyyy-MM-dd`, `yyyy/MM/dd`, `yyyy-MM-dd HH:mm:ss`, `yyyy-MM-dd'T'HH:mm:ss`).
- **Batch limits**: up to **40 tracking numbers** per batch request (and **1** per real-time lookup).
- **Automatic retries**: transient `429` and `5xx` responses retry automatically with backoff (configurable via `maxRetries`, default `2`).
- **Webhook signature formula**: `sha256("{rawRequestBody}/{apiKey}")` (lowercase hex compared against the `sign` header in constant time).
- **Custom base URL**: pass a custom `baseUrl` / `baseURL` (or `_17TRACK_BASE_URL` for CLI) when targeting staging/sandbox endpoints.

---

## API Versions & Branch Matrix

Versioning follows **`API_MAJOR.API_MINOR.SDK_PATCH`** — pick the major.minor matching your 17TRACK API version:

| API Version | Branch | SDK Version | Package / Module | Endpoint Prefix | Status |
| --- | --- | --- | --- | --- | --- |
| `v2.4` | `main` | `v2.4.0` | `net.17track:17track-sdk` | `/track/v2.4` + `/awb/v2` | Latest (Tracking API 2.4 + Air Cargo API 2.0) |
| `v2.2` | `api/v2.2` | `v2.2.0` | `net.17track:17track-sdk` | `/track/v2.2` | Legacy (Tracking API 2.2) |
| `v2.1` | `api/v2.1` | `v2.1.0` | `net.17track:17track-sdk` | `/track/v2.1` | Legacy (Tracking API 2.1) |
| `v2.0` | `api/v2.0` | `v2.0.0` | `net.17track:17track-sdk` | `/track/v2` | Legacy (Tracking API 2.0) |
| `v1.0` | `api/v1.0` | `v1.0.0` | `net.17track:17track-sdk` | `/track/v1` | Deprecated (Tracking API 1.0) |

---

## Generated Repository Notice

This repository is published automatically from the official 17TRACK OpenAPI specifications and verified end-to-end before every release. Please open an [Issue](https://github.com/17TRACK/17track-sdk-java/issues) for bug reports or questions rather than editing generated code directly.

See [CHANGELOG.md](./CHANGELOG.md), [CONTRIBUTING.md](./CONTRIBUTING.md), and [LICENSE](./LICENSE) (MIT).
