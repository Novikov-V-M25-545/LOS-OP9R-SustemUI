package com.android.systemui.flashlight.shared.model;

import com.android.systemui.flashlight.shared.model.FlashlightModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightModel$Unavailable$Permanently$NotSupported implements FlashlightModel.Unavailable {
    public static final FlashlightModel$Unavailable$Permanently$NotSupported INSTANCE = new FlashlightModel$Unavailable$Permanently$NotSupported();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof FlashlightModel$Unavailable$Permanently$NotSupported);
    }

    public final int hashCode() {
        return 1233835100;
    }

    public final String toString() {
        return "NotSupported";
    }
}
