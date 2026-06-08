package com.android.systemui.util.wrapper;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Trace;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.android.systemui.util.animation.ScreenOffAnimationGuardKt;
import com.android.systemui.util.animation.ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LottieViewWrapper extends LottieAnimationView {
    @Override // com.airbnb.lottie.LottieAnimationView, android.view.View
    public final void invalidate() {
        String str = Reflection.getOrCreateKotlinClass(getClass()) + " invalidate";
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, str);
        }
        try {
            super.invalidate();
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ScreenOffAnimationGuardKt.$r8$clinit;
        if (Build.IS_ENG || Build.IS_USERDEBUG) {
            Drawable drawable = getDrawable();
            LottieDrawable lottieDrawable = drawable instanceof LottieDrawable ? (LottieDrawable) drawable : null;
            if (lottieDrawable == null || Intrinsics.areEqual(getTag(R.id.screen_off_animation_guard_set), Integer.valueOf(System.identityHashCode(lottieDrawable)))) {
                return;
            }
            WeakReference weakReference = new WeakReference(this);
            ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1 screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1 = new ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1();
            screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1.$animationView = weakReference;
            screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1.$this_enableScreenOffAnimationGuard = this;
            VarHandle.storeStoreFence();
            setTag(R.id.screen_off_animation_guard_reported_wtf, Boolean.FALSE);
            setTag(R.id.screen_off_animation_guard_screen_off_updates, 0);
            lottieDrawable.animator.addUpdateListener(screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1);
            setTag(R.id.screen_off_animation_guard_set, Integer.valueOf(System.identityHashCode(lottieDrawable)));
        }
    }
}
