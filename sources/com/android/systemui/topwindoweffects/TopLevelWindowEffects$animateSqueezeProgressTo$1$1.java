package com.android.systemui.topwindoweffects;

import android.os.Handler;
import android.view.Choreographer;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.appzoomout.AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopLevelWindowEffects$animateSqueezeProgressTo$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ TopLevelWindowEffects this$0;

    /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$animateSqueezeProgressTo$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ TopLevelWindowEffects this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            AppZoomOutController.AppZoomOutImpl appZoomOutImpl = (AppZoomOutController.AppZoomOutImpl) obj;
            float f = this.this$0.squeezeProgress;
            long vsyncId = Choreographer.getInstance().getVsyncId();
            Handler handler = this.this$0.mainHandler;
            ShellExecutor shellExecutor = appZoomOutImpl.this$0.mMainExecutor;
            AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0 appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0 = new AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0();
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$0 = appZoomOutImpl;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$1 = f;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$2 = vsyncId;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$3 = handler;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        TopLevelWindowEffects topLevelWindowEffects = this.this$0;
        topLevelWindowEffects.squeezeProgress = ((Float) this.$this_apply.getAnimatedValue()).floatValue();
        Optional optional = topLevelWindowEffects.appZoomOutOptional;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = topLevelWindowEffects;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
    }
}
