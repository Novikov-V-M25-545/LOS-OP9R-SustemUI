package com.android.systemui.keyboard.stickykeys.shared.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Locked {
    public boolean locked;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Locked m2309boximpl(boolean z) {
        Locked locked = new Locked();
        locked.locked = z;
        VarHandle.storeStoreFence();
        return locked;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Locked) && this.locked == ((Locked) obj).locked;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.locked);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("Locked(locked=", ")", this.locked);
    }
}
