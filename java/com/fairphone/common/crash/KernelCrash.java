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

/**
 * Class used for providing information for kernel crashes.
 */
public final class KernelCrash extends Crash {

    /**
     * Kernel log prior to reboot.
     *
     * On Linux kernels <= 3.4, log information is preserved over reboots and stored in RAM. Logs
     * are accessible from `/prop/last_kmsg`.
     *
     * On Linux kernels > 3.4, `pstore` and `ramoops` drivers are used to store logs. Logs are
     * accessible from `/sys/fs/pstore/console-ramoops`.
     */
    private final @NonNull String mLastKMsg;

    /**
     * The kernel stores reasons for booting in /proc/sys/kernel/boot_reason.
     */
    private final @NonNull String mBootReason;

    /**
     * The device stores reasons for powering on in /proc/sys/qpnp-power-on/pon_reason.
     */
    private final @NonNull String mPowerOnReason;

    /**
     * The device stores reasons for powering off in /proc/sys/qpnp-power-on/poff_reason.
     */
    private final @NonNull String mPowerOffReason;

    /**
     * Default constructor.
     *
     * @param timestamp The epoch Unix timestamp of the crash.
     * @param uptime The cumulative uptime since the last kernel crash in milliseconds.
     * @param lastKMsg The kernel log before rebooting.
     * @param bootReason The boot reason.
     * @param powerOnReason The power on reason.
     * @param powerOffReason The power off reason.
     */
    public KernelCrash(long timestamp, long uptime,
            @NonNull String lastKMsg,
            @NonNull String bootReason,
            @NonNull String powerOnReason,
            @NonNull String powerOffReason) {
        super(timestamp, uptime);

        mLastKMsg = lastKMsg;
        mBootReason = bootReason;
        mPowerOnReason = powerOnReason;
        mPowerOffReason = powerOffReason;
    }

    @NonNull
    public String getLastKMsg() {
        return mLastKMsg;
    }

    @NonNull
    public String getBootReason() {
        return mBootReason;
    }

    @NonNull
    public String getPowerOnReason() {
        return mPowerOnReason;
    }

    @NonNull
    public String getPowerOffReason() {
        return mPowerOffReason;
    }
}
