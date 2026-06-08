package com.android.systemui.inputdevice.tutorial.data.model;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceSchedulerInfo {
    public Instant firstConnectionTime;
    public Instant launchedTime;
    public Instant notifiedTime;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSchedulerInfo)) {
            return false;
        }
        DeviceSchedulerInfo deviceSchedulerInfo = (DeviceSchedulerInfo) obj;
        return Intrinsics.areEqual(this.launchedTime, deviceSchedulerInfo.launchedTime) && Intrinsics.areEqual(this.firstConnectionTime, deviceSchedulerInfo.firstConnectionTime) && Intrinsics.areEqual(this.notifiedTime, deviceSchedulerInfo.notifiedTime);
    }

    public final int hashCode() {
        Instant instant = this.launchedTime;
        int iHashCode = (instant == null ? 0 : instant.hashCode()) * 31;
        Instant instant2 = this.firstConnectionTime;
        int iHashCode2 = (iHashCode + (instant2 == null ? 0 : instant2.hashCode())) * 31;
        Instant instant3 = this.notifiedTime;
        return iHashCode2 + (instant3 != null ? instant3.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceSchedulerInfo(launchedTime=" + this.launchedTime + ", firstConnectionTime=" + this.firstConnectionTime + ", notifiedTime=" + this.notifiedTime + ")";
    }
}
