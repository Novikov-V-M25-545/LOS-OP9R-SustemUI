package com.android.systemui.animation;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1 implements Runnable {
    public static final ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1 INSTANCE = new ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1();

    @Override // java.lang.Runnable
    public final void run() {
        Log.wtf("ActivityTransitionAnimator", "The remote animation was neither cancelled or started within 5000");
    }
}
