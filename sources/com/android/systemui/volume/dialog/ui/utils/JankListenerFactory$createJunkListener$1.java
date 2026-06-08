package com.android.systemui.volume.dialog.ui.utils;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.jank.InteractionJankMonitor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class JankListenerFactory$createJunkListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$BooleanRef $trackedStart;
    public /* synthetic */ String $type;
    public /* synthetic */ View $view;
    public /* synthetic */ JankListenerFactory this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.utils.JankListenerFactory$createJunkListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ JankListenerFactory this$0;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            JankListenerFactory jankListenerFactory = this.this$0;
            if (z) {
                jankListenerFactory.interactionJankMonitor.cancel(55);
            } else {
                jankListenerFactory.interactionJankMonitor.end(55);
            }
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        JankListenerFactory jankListenerFactory = this.this$0;
        Ref$BooleanRef ref$BooleanRef = this.$trackedStart;
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        jankListenerFactory.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(55, this.$view).setTag(this.$type));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = jankListenerFactory;
        VarHandle.storeStoreFence();
        dynamicAnimation.addEndListener(anonymousClass1);
    }
}
