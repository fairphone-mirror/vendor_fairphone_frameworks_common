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

/**
 * Provide an interface extending Android's framework.
 *
 * This entry point exposes additional framework APIs for communicating with Fairphone's
 * applications.
 */
public abstract class Core {

    private static final int LIBRARY_VERSION = 0;

    /**
     * Get this interface's version number.
     *
     * @return The installed library version.
     */
    public final int getVersion() {
        return LIBRARY_VERSION;
    }
}
