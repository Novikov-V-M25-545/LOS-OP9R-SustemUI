package com.android.systemui.statusbar.notification;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ PropertyData $propertyData;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        PropertyData propertyData = this.$propertyData;
        propertyData.animator = null;
        propertyData.doubleOvershootAvoidingListener = null;
        propertyData.offset = 0.0f;
    }
}
