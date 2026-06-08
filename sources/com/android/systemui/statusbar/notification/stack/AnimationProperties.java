package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.ArrayMap;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AnimationProperties {
    public long delay;
    public long duration;
    public Consumer mAnimationEndAction;
    public ArrayMap mInterpolatorMap;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.AnimationProperties$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimationFilter {
        @Override // com.android.systemui.statusbar.notification.stack.AnimationFilter
        public final boolean shouldAnimateProperty(Property property) {
            return true;
        }
    }

    public DynamicAnimation.OnAnimationEndListener getAnimationEndListener(Property property) {
        Consumer consumer = this.mAnimationEndAction;
        if (consumer == null) {
            return null;
        }
        AnimationProperties$$ExternalSyntheticLambda0 animationProperties$$ExternalSyntheticLambda0 = new AnimationProperties$$ExternalSyntheticLambda0();
        animationProperties$$ExternalSyntheticLambda0.f$1 = property;
        animationProperties$$ExternalSyntheticLambda0.f$2 = consumer;
        VarHandle.storeStoreFence();
        return animationProperties$$ExternalSyntheticLambda0;
    }

    public AnimationFilter getAnimationFilter() {
        return new AnonymousClass1();
    }

    public AnimatorListenerAdapter getAnimationFinishListener(final Property property) {
        final Consumer consumer = this.mAnimationEndAction;
        if (consumer == null) {
            return null;
        }
        return new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.AnimationProperties.2
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Consumer consumer2;
                if (this.mCancelled || (consumer2 = consumer) == null) {
                    return;
                }
                consumer2.accept(property);
            }
        };
    }

    public Consumer getAnimationStartListener() {
        return null;
    }

    public final void setCustomInterpolator(Property property, Interpolator interpolator) {
        if (this.mInterpolatorMap == null) {
            this.mInterpolatorMap = new ArrayMap();
        }
        this.mInterpolatorMap.put(property, interpolator);
    }

    public boolean wasAdded(View view) {
        return false;
    }
}
