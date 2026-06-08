package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxInputItems {
    public ReachabilityGestureListener gestureListener;
    public LetterboxInputDetector inputDetector;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxInputItems)) {
            return false;
        }
        LetterboxInputItems letterboxInputItems = (LetterboxInputItems) obj;
        return Intrinsics.areEqual(this.inputDetector, letterboxInputItems.inputDetector) && Intrinsics.areEqual(this.gestureListener, letterboxInputItems.gestureListener);
    }

    public final int hashCode() {
        return this.gestureListener.hashCode() + (this.inputDetector.hashCode() * 31);
    }

    public final String toString() {
        return "LetterboxInputItems(inputDetector=" + this.inputDetector + ", gestureListener=" + this.gestureListener + ")";
    }
}
