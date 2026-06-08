package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RemainingAttempts {
    public final String message;
    public final Integer remaining;

    public /* synthetic */ RemainingAttempts() {
        this(null, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemainingAttempts)) {
            return false;
        }
        RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
        return Intrinsics.areEqual(this.remaining, remainingAttempts.remaining) && Intrinsics.areEqual(this.message, remainingAttempts.message);
    }

    public final int hashCode() {
        Integer num = this.remaining;
        return this.message.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "RemainingAttempts(remaining=" + this.remaining + ", message=" + this.message + ")";
    }

    public RemainingAttempts(Integer num, String str) {
        this.remaining = num;
        this.message = str;
    }
}
