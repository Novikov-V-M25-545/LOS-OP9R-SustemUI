package com.android.systemui.statusbar.notification.stack;

import android.util.Property;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AnimationProperties$$ExternalSyntheticLambda0 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Property f$1;
    public /* synthetic */ Consumer f$2;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        Property property = this.f$1;
        Consumer consumer = this.f$2;
        if (z || consumer == null) {
            return;
        }
        consumer.accept(property);
    }
}
