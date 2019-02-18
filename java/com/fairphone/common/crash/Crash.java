/*
 * Copyright 2019 Fairphone B.V.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.fairphone.common.crash;

/**
 * Abstract class used for representing crash information.
 */
public abstract class Crash {

    /**
     * The epoch Unix timestamp of the crash.
     */
    private final long mTimestampMs;

    /**
     * This value is the cumulative duration since the last crash of this type.
     *
     * This value persists reboots and is used to calculate the Mean Time Before Failures for a
     * particular crash.
     */
    private final long mUptimeMs;

    /**
     * Default constructor.
     *
     * @param timestamp The epoch Unix timestamp of the crash.
     * @param uptime The cumulative uptime in milliseconds since the last crash of this type.
     */
    public Crash(long timestamp, long uptime) {
        mTimestampMs = timestamp;
        mUptimeMs = uptime;
    }

    public final long getTimestamp() {
        return mTimestampMs;
    }

    public final long getUptime() {
        return mUptimeMs;
    }
}
