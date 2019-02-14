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
package com.fairphone.common;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.util.Log;
import android.util.Pair;

import java.util.ArrayList;
import java.util.List;

final class CoreImpl extends Core {

    CoreImpl() {}

    /** {@inheritDoc} */
    @Override
    public void logcatStart(@NonNull @LogcatBuffer String... bufferNames) {
        // TODO: Start logcat logging
        return;
    }

    /** {@inheritDoc} */
    @Override
    public void logcatStop() {
        // TODO: Stop logcat logging
        return;
    }

    /** {@inheritDoc} */
    @NonNull
    @Override
    public List<String> getModuleList() {
        List<String> modules = new ArrayList<>();
        //TODO: Get list of ModuleName
        return modules;
    }

    /** {@inheritDoc} */
    @Nullable
    @Override
    public String getModuleId(@NonNull @ModuleName String module) {
        String id = null;

        switch(module) {
            case BATTERY_MODULE:
                //TODO: Get id
                break;
            case BOTTOM_MODULE:
                //TODO: Get id
                break;
            case CAMERA_MODULE:
                //TODO: Get id
                break;
            case CORE_MODULE:
                //TODO: Get id
                break;
            case DISPLAY_MODULE:
                //TODO: Get id
                break;
            case SPEAKER_MODULE:
                //TODO: Get id
                break;
            case TOP_MODULE:
                //TODO: Get id
                break;
            default:
                Log.e(TAG, "Unhandled module: " + module);
                break;
        }

        return id;
    }

    /** {@inheritDoc} */
    @Nullable
    @Override
    public String getModuleInfo(@NonNull @ModuleName String module) {
        String description = null;

        switch(module) {
            case BATTERY_MODULE:
                //TODO: Get description
                break;
            case BOTTOM_MODULE:
                //TODO: Get description
                break;
            case CAMERA_MODULE:
                //TODO: Get description
                break;
            case CORE_MODULE:
                //TODO: Get description
                break;
            case DISPLAY_MODULE:
                //TODO: Get description
                break;
            case SPEAKER_MODULE:
                //TODO: Get description
                break;
            case TOP_MODULE:
                //TODO: Get description
                break;
            default:
                Log.e(TAG, "Unhandled module: " + module);
                break;
        }

        return description;
    }
}
