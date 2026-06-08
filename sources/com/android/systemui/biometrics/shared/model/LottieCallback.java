package com.android.systemui.biometrics.shared.model;

import com.airbnb.lottie.model.KeyPath;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieCallback {
    public final int color;
    public final KeyPath keypath;

    public LottieCallback(KeyPath keyPath, int i) {
        this.keypath = keyPath;
        this.color = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieCallback)) {
            return false;
        }
        LottieCallback lottieCallback = (LottieCallback) obj;
        return Intrinsics.areEqual(this.keypath, lottieCallback.keypath) && this.color == lottieCallback.color;
    }

    public final int hashCode() {
        return Integer.hashCode(this.color) + (this.keypath.hashCode() * 31);
    }

    public final String toString() {
        return "LottieCallback(keypath=" + this.keypath + ", color=" + this.color + ")";
    }
}
