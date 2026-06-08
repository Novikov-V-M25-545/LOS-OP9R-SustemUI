package com.android.systemui.navigationbar.gestural;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.navigationbar.gestural.NavigationHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationHandle$$ExternalSyntheticLambda0 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        NavigationHandle.AnonymousClass1 anonymousClass1 = NavigationHandle.PULSE_ANIMATION_PROGRESS;
        return f <= 0.9f ? Interpolators.clampToProgress(Interpolators.LEGACY, f, 0.0f, 0.9f) : 1.0f - Interpolators.clampToProgress(Interpolators.LINEAR, f, 0.9f, 1.0f);
    }
}
