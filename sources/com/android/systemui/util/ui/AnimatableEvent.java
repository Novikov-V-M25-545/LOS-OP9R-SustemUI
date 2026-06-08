package com.android.systemui.util.ui;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatableEvent {
    public final boolean startAnimating;
    public final Object value;

    public AnimatableEvent(Object obj, boolean z) {
        this.value = obj;
        this.startAnimating = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatableEvent)) {
            return false;
        }
        AnimatableEvent animatableEvent = (AnimatableEvent) obj;
        return Intrinsics.areEqual(this.value, animatableEvent.value) && this.startAnimating == animatableEvent.startAnimating;
    }

    public final int hashCode() {
        Object obj = this.value;
        return Boolean.hashCode(this.startAnimating) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "AnimatableEvent(value=" + this.value + ", startAnimating=" + this.startAnimating + ")";
    }
}
