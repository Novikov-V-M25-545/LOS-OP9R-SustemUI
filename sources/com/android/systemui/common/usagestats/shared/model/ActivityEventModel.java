package com.android.systemui.common.usagestats.shared.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityEventModel {
    public int instanceId;
    public Lifecycle lifecycle;
    public String packageName;
    public long timestamp;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Lifecycle {
        public static final /* synthetic */ Lifecycle[] $VALUES;
        public static final Lifecycle DESTROYED;
        public static final Lifecycle PAUSED;
        public static final Lifecycle RESUMED;
        public static final Lifecycle STOPPED;
        public static final Lifecycle UNKNOWN;

        static {
            Lifecycle lifecycle = new Lifecycle("UNKNOWN", 0);
            UNKNOWN = lifecycle;
            Lifecycle lifecycle2 = new Lifecycle("RESUMED", 1);
            RESUMED = lifecycle2;
            Lifecycle lifecycle3 = new Lifecycle("PAUSED", 2);
            PAUSED = lifecycle3;
            Lifecycle lifecycle4 = new Lifecycle("STOPPED", 3);
            STOPPED = lifecycle4;
            Lifecycle lifecycle5 = new Lifecycle("DESTROYED", 4);
            DESTROYED = lifecycle5;
            Lifecycle[] lifecycleArr = {lifecycle, lifecycle2, lifecycle3, lifecycle4, lifecycle5};
            $VALUES = lifecycleArr;
            EnumEntriesKt.enumEntries(lifecycleArr);
        }

        public static Lifecycle valueOf(String str) {
            return (Lifecycle) Enum.valueOf(Lifecycle.class, str);
        }

        public static Lifecycle[] values() {
            return (Lifecycle[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityEventModel)) {
            return false;
        }
        ActivityEventModel activityEventModel = (ActivityEventModel) obj;
        return this.instanceId == activityEventModel.instanceId && Intrinsics.areEqual(this.packageName, activityEventModel.packageName) && this.lifecycle == activityEventModel.lifecycle && this.timestamp == activityEventModel.timestamp;
    }

    public final int hashCode() {
        return Long.hashCode(this.timestamp) + ((this.lifecycle.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.instanceId) * 31, this.packageName, 31)) * 31);
    }

    public final String toString() {
        int i = this.instanceId;
        String str = this.packageName;
        Lifecycle lifecycle = this.lifecycle;
        long j = this.timestamp;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "ActivityEventModel(instanceId=", ", packageName=", str, ", lifecycle=");
        sbM.append(lifecycle);
        sbM.append(", timestamp=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }
}
