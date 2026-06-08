package com.android.systemui.brightness.shared.model;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LinearBrightness {
    public float floatValue;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LinearBrightness m944boximpl(float f) {
        LinearBrightness linearBrightness = new LinearBrightness();
        linearBrightness.floatValue = f;
        VarHandle.storeStoreFence();
        return linearBrightness;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m945toStringimpl(float f) {
        return "LinearBrightness(floatValue=" + f + ")";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LinearBrightness) && Float.compare(this.floatValue, ((LinearBrightness) obj).floatValue) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.floatValue);
    }

    public final String toString() {
        return m945toStringimpl(this.floatValue);
    }
}
