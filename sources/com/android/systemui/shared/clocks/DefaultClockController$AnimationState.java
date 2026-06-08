package com.android.systemui.shared.clocks;

import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultClockController$AnimationState {
    public float fraction;
    public boolean isActive;

    public DefaultClockController$AnimationState(float f) {
        this.fraction = f;
        this.isActive = f > 0.5f;
    }

    public final Pair update(float f) {
        float f2 = this.fraction;
        if (f == f2) {
            return new Pair(Boolean.valueOf(this.isActive), Boolean.FALSE);
        }
        boolean z = this.isActive;
        boolean z2 = (f2 == 0.0f && f == 1.0f) || (f2 == 1.0f && f == 0.0f);
        boolean z3 = f > f2;
        this.isActive = z3;
        this.fraction = f;
        return new Pair(Boolean.valueOf(z != z3), Boolean.valueOf(z2));
    }
}
