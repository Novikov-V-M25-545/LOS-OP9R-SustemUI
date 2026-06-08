package com.android.systemui.animation;

import android.graphics.Rect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface LaunchableView {
    default Rect getPaddingForLaunchAnimation() {
        return new Rect();
    }

    void setShouldBlockVisibilityChanges(boolean z);

    default void onActivityLaunchAnimationEnd() {
    }
}
