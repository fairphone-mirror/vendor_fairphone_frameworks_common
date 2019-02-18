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

import android.annotation.NonNull;
import android.annotation.Nullable;

/**
 * Class used for providing information for application crashes.
 */
public final class AppCrash extends Crash {

    private final @NonNull String mPackageName;
    private final @Nullable String mStackTrace;

    /**
     * @param timestamp The epoch Unix timestamp of the crash.
     * @param durationMs Duration in milliseconds since the last application crash of any type.
     * @param packageName The package name of the crashing application.
     */
    public AppCrash(long timestamp, long durationMs, @NonNull String packageName) {
        this(timestamp, durationMs, packageName, null);
    }

    /**
     * @param timestamp The epoch Unix timestamp of the crash.
     * @param durationMs Duration in milliseconds since the last application crash of any type.
     * @param packageName The package name of the crashing application.
     * @param stackTrace The stack trace for the application crash.
     */
    public AppCrash(long timestamp, long durationMs,
            @NonNull String packageName,
            @Nullable String stackTrace) {
        super(timestamp, durationMs);

        mPackageName = packageName;
        mStackTrace = stackTrace;
    }

    @NonNull
    public String getPackageName() {
        return mPackageName;
    }

    @Nullable
    public String getStackTrace() {
        return mStackTrace;
    }
}
