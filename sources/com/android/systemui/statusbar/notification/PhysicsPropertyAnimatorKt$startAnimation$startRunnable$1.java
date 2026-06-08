package com.android.systemui.statusbar.notification;

import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 implements Runnable {
    public /* synthetic */ Ref$ObjectRef $animator;
    public /* synthetic */ PropertyData $propertyData;

    @Override // java.lang.Runnable
    public final void run() {
        ((SpringAnimation) this.$animator.element).animateToFinalPosition(0.0f);
        this.$propertyData.delayRunnable = null;
        ((SpringAnimation) this.$animator.element).start();
        this.$propertyData.endedBeforeStartingCleanupHandler = null;
    }
}
