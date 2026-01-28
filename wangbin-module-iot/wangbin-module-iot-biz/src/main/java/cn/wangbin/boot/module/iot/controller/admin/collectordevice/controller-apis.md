# Controller API Digest

_Last updated: 2026-01-27_

This document summarizes every controller that lives under `com.wangbin.collector.api.controller` so that external systems can integrate with the exposed REST endpoints. All endpoints speak JSON over HTTP unless noted otherwise.

## CacheController (`/api/cache`)
Provides cache insights backed by `MultiLevelCacheManager`.

| Method | Path | Purpose | Request Details | Response Highlights |
| --- | --- | --- | --- | --- |
| GET | /api/cache/stats | Retrieve aggregated cache statistics. | None. | Map keyed by metric name (`hitRate`, `missRate`, `evictions`, per-level stats, etc.). |
| GET | /api/cache/health | Report the health of each cache layer. | None. | Overall health map such as `status`, per-layer heartbeat, lag, and error counts. |

## ConfigController
`ConfigController` is currently only a stub (no Spring annotations or endpoints). There is nothing to invoke right now.

## DataController (`/api/data`)
Read-only data access plus adaptive reset utilities.

### GET /api/data/device/{deviceId}/point/{pointId}
- **Use case**: Pull the most recent processed value for one data point on a device.
- **Path variables**: `deviceId`, `pointId`.
- **Response**: Map containing identifiers (`deviceId`, `pointId`, `pointName`, `pointCode`), type metadata (`dataType`), processed payload (`value`, `rawValue`, `processedValue`), quality info (`quality`, `qualityDescription`, `qualityLevel`, `qualityAcceptable`), processing context (`processMessage`, `processSuccess`, `skipped`, `processorName`, `processingTime`, `metadata`), `timestamp`, and `status` ("success" / "error").

### GET /api/data/device/{deviceId}
- **Use case**: Fetch all point readings for a device (optionally filtered).
- **Query**: Optional repeated `pointIds` query param to limit the set.
- **Response**: `{ deviceId, dataCount, data: { <pointId>: { pointId, pointName, pointCode, dataType, value/rawValue/... } }, timestamp, status }`. Errors place `status="error"` and include `message`.

### GET /api/data/devices
- **Use case**: Discover all configured devices and their point counts.
- **Response**: `{ deviceCount, devices: [ { deviceId, pointCount } ], timestamp, status }`.

### GET /api/data/device/{deviceId}/points
- **Use case**: Retrieve the static configuration (name/code/type/unit) for every data point on one device.
- **Response**: `{ deviceId, pointCount, points: [ { pointId, pointName, pointCode, dataType, unit } ], timestamp, status }`.

### POST /api/data/device/{deviceId}/reset-adaptive
- **Use case**: Reset adaptive collection parameters for every point on `deviceId` via `AdaptiveCollectionUtil`.
- **Response**: `{ code: 200|400, message }` where success text is "reset succeeded".

## DeviceController (`/api/device`)
Controls the collection service lifecycle per device.

| Method | Path | Purpose | Response Schema |
| --- | --- | --- | --- |
| POST | /api/device/{deviceId}/start | Start data collection thread(s) for the device. Returns `status` (success/error) plus `message`. |
| POST | /api/device/{deviceId}/stop | Stop collection for the device. Same envelope as `start`. |
| POST | /api/device/reload | Reload configuration for every device. Response carries `timestamp`, `status`, `message`. |
| GET | /api/device/{deviceId}/status | Fetch live status map from `CollectionService`. Response adds `data` containing service-specific fields. |
| GET | /api/device/statistics | List aggregate statistics, keyed by device id, as returned by `collectionService.getAllStatistics()`. |
| GET | /api/device/running | Enumerate currently running device ids with `count`. |
| GET | /api/device/{deviceId}/running | Boolean probe that answers whether the device is collecting (`running: true|false`). |

All endpoints that include `deviceId` return a base envelope `{ deviceId, timestamp, status, ... }`.

## HealthController
- **Path**: GET /health (no prefix).
- **Purpose**: Delegates to `SystemHealthService#getSystemHealth()` and returns the resulting `HealthStatus` DTO (health level, component list, messages). Use this for liveness/readiness checks.

## MonitorController (`/monitor`)
Read-only monitoring surfaces backed by the collector monitoring subsystem.

| Method | Path | Output Type | Notes |
| --- | --- | --- | --- |
| GET | /monitor/cache | `CacheMetricsSnapshot` | Hit/miss stats, eviction trend, per-level load. |
| GET | /monitor/devices | `DeviceStatusSnapshot` | Aggregated device state (online/offline/error counts). |
| GET | /monitor/performance | `List<CollectorMetrics>` | Per-collector throughput, latency, and queue depth metrics. |
| GET | /monitor/system | `SystemResourceSnapshot` | Host CPU, memory, disk, network KPIs. |
| GET | /monitor/errors | `ExceptionStatsSnapshot` | Recent exceptions grouped by type, plus counters and timestamps. |

---
**Integration Tips**
- All controllers return JSON; error branches always include either `status="error"` or a non-200 `code` plus a descriptive `message`.
- Time fields are server-side Unix epoch milliseconds created with `System.currentTimeMillis()`.
- Authentication/authorization is not enforced at the controller layer; secure these endpoints via the deployment platform (gateway, filter, etc.) if needed.
