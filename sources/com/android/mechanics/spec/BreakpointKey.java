package com.android.mechanics.spec;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BreakpointKey {
    public final String debugLabel;
    public final Object identity;
    public static final BreakpointKey MinLimit = new BreakpointKey("built-in::min", 2);
    public static final BreakpointKey MaxLimit = new BreakpointKey("built-in::max", 2);

    public BreakpointKey(String str, int i) {
        str = (i & 1) != 0 ? null : str;
        Object obj = new Object();
        this.debugLabel = str;
        this.identity = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (BreakpointKey.class.equals(obj != null ? obj.getClass() : null)) {
            return Intrinsics.areEqual(this.identity, ((BreakpointKey) obj).identity);
        }
        return false;
    }

    public final int hashCode() {
        return this.identity.hashCode();
    }

    public final String toString() {
        String str = this.debugLabel;
        if (str == null) {
            str = "";
        }
        int iIdentityHashCode = System.identityHashCode(this.identity);
        CharsKt.checkRadix(16);
        return MotionLayout$$ExternalSyntheticOutline0.m("BreakpointKey(", str, "@", StringsKt.padStart(8, Integer.toString(iIdentityHashCode, 16)), ")");
    }
}
