# Time Series Analytics Platform

A modular time-series data processing engine built for the AICTE – EduSkills Virtual Internship Program. It ingests sequential time-stamped records, filters data across temporal boundaries, computes streaming statistics, and formats results for downstream export[cite: 1, 2, 6, 11].

## Overview

The platform is organized into five standalone command-line modules that read input from standard input (`stdin`) and emit structured JSON-like output strings[cite: 6, 7, 8, 9, 10, 11]:

1. **Time Series Data Ingestion (`src/DataIngestion.java`)** – Parses `timestamp, value` entries and formats each record with its timestamp and value (or an empty key array for blank lines).
2. **Temporal Range Query (`src/TemporalRangeQuery.java`)** – Filters entries in `timestamp, value, startRange, endRange` format, returning values whose timestamps fall inclusively between `startRange` and `endRange`.
3. **Running Average Calculator (`src/RunningAverageCalculator.java`)** – Computes the cumulative average after every incoming numeric observation[cite: 9].
4. **Peak Detection (`src/PeakDetection.java`)** – Tracks and outputs the maximum value observed from the start of the stream up to each point[cite: 10].
5. **Analytics JSON Exporter (`src/AnalyticsJsonExporter.java`)** – Serializes `timestamp, value` records into JSON entries containing `time` and `val` fields[cite: 11].

## Project Structure

```text
time-series-analytics-platform/
├── src/
│   ├── DataIngestion.java
│   ├── TemporalRangeQuery.java
│   ├── RunningAverageCalculator.java
│   ├── PeakDetection.java
│   └── AnalyticsJsonExporter.java
├── sample_data/
│   ├── series.csv
│   ├── range_query.csv
│   └── stream_values.txt
├── .gitignore
└── README.md
