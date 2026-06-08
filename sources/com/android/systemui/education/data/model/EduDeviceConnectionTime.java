package com.android.systemui.education.data.model;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EduDeviceConnectionTime {
    public final Instant keyboardFirstConnectionTime;
    public final Instant touchpadFirstConnectionTime;

    public EduDeviceConnectionTime(Instant instant, Instant instant2) {
        this.keyboardFirstConnectionTime = instant;
        this.touchpadFirstConnectionTime = instant2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EduDeviceConnectionTime)) {
            return false;
        }
        EduDeviceConnectionTime eduDeviceConnectionTime = (EduDeviceConnectionTime) obj;
        return Intrinsics.areEqual(this.keyboardFirstConnectionTime, eduDeviceConnectionTime.keyboardFirstConnectionTime) && Intrinsics.areEqual(this.touchpadFirstConnectionTime, eduDeviceConnectionTime.touchpadFirstConnectionTime);
    }

    public final int hashCode() {
        Instant instant = this.keyboardFirstConnectionTime;
        int iHashCode = (instant == null ? 0 : instant.hashCode()) * 31;
        Instant instant2 = this.touchpadFirstConnectionTime;
        return iHashCode + (instant2 != null ? instant2.hashCode() : 0);
    }

    public final String toString() {
        return "EduDeviceConnectionTime(keyboardFirstConnectionTime=" + this.keyboardFirstConnectionTime + ", touchpadFirstConnectionTime=" + this.touchpadFirstConnectionTime + ")";
    }
}
