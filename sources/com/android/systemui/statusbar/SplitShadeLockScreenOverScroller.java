package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.Dumpable;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitShadeLockScreenOverScroller implements LockScreenShadeOverScroller {
    public static final PathInterpolator RELEASE_OVER_SCROLL_INTERPOLATOR = new PathInterpolator(0.17f, 0.0f, 0.0f, 1.0f);
    public Context context;
    public float expansionDragDownAmount;
    public int maxOverScrollAmount;
    public Function0 nsslControllerProvider;
    public int previousOverscrollAmount;
    public Function0 qSProvider;
    public Animator releaseOverScrollAnimator;
    public long releaseOverScrollDuration;
    public Lazy scrimController;
    public StatusBarStateControllerImpl statusBarStateController;
    public int transitionToFullShadeDistance;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.SplitShadeLockScreenOverScroller$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            SplitShadeLockScreenOverScroller splitShadeLockScreenOverScroller = this.this$0;
            Resources resources = splitShadeLockScreenOverScroller.context.getResources();
            splitShadeLockScreenOverScroller.transitionToFullShadeDistance = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_full_transition_distance);
            splitShadeLockScreenOverScroller.maxOverScrollAmount = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_max_over_scroll_amount);
            splitShadeLockScreenOverScroller.releaseOverScrollDuration = resources.getInteger(R.integer.lockscreen_shade_over_scroll_release_duration);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.SplitShadeLockScreenOverScroller$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Dumpable {
        public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            SplitShadeLockScreenOverScroller splitShadeLockScreenOverScroller = this.this$0;
            int i = splitShadeLockScreenOverScroller.transitionToFullShadeDistance;
            int i2 = splitShadeLockScreenOverScroller.maxOverScrollAmount;
            long j = splitShadeLockScreenOverScroller.releaseOverScrollDuration;
            int i3 = splitShadeLockScreenOverScroller.previousOverscrollAmount;
            float f = splitShadeLockScreenOverScroller.expansionDragDownAmount;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "\n            SplitShadeLockScreenOverScroller:\n                Resources:\n                    transitionToFullShadeDistance: ", "\n                    maxOverScrollAmount: ", "\n                    releaseOverScrollDuration: ");
            sbM.append(j);
            sbM.append("\n                State:\n                    previousOverscrollAmount: ");
            sbM.append(i3);
            sbM.append("\n                    expansionDragDownAmount: ");
            sbM.append(f);
            sbM.append("\n            ");
            printWriter.println(StringsKt__IndentKt.trimIndent(sbM.toString()));
        }
    }

    public final void finishAnimations$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        Animator animator = this.releaseOverScrollAnimator;
        if (animator != null) {
            animator.end();
        }
        this.releaseOverScrollAnimator = null;
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public final void setExpansionDragDownAmount(float f) {
        int i;
        Function0 function0 = this.nsslControllerProvider;
        if (this.expansionDragDownAmount == f) {
            return;
        }
        this.expansionDragDownAmount = f;
        int i2 = this.statusBarStateController.mState;
        if (i2 == 1) {
            float height = ((NotificationStackScrollLayoutController) function0.invoke()).mView.getHeight();
            int overshootInterpolation = (int) (Interpolators.getOvershootInterpolation(MathUtils.saturate(f / height), this.transitionToFullShadeDistance / height) * this.maxOverScrollAmount);
            QS qs = (QS) this.qSProvider.invoke();
            if (qs != null) {
                qs.setOverScrollAmount(overshootInterpolation);
            }
            ScrimView scrimView = ((ScrimController) this.scrimController.get()).mNotificationsScrim;
            if (scrimView != null) {
                scrimView.setTranslationY(overshootInterpolation);
            }
            ((NotificationStackScrollLayoutController) function0.invoke()).setOverScrollAmount(overshootInterpolation);
            this.previousOverscrollAmount = overshootInterpolation;
            return;
        }
        if (i2 == 1 || (i = this.previousOverscrollAmount) == 0) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
        SplitShadeLockScreenOverScroller$releaseOverScroll$1 splitShadeLockScreenOverScroller$releaseOverScroll$1 = new SplitShadeLockScreenOverScroller$releaseOverScroll$1();
        splitShadeLockScreenOverScroller$releaseOverScroll$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(splitShadeLockScreenOverScroller$releaseOverScroll$1);
        valueAnimatorOfInt.setInterpolator(RELEASE_OVER_SCROLL_INTERPOLATOR);
        valueAnimatorOfInt.setDuration(this.releaseOverScrollDuration);
        valueAnimatorOfInt.start();
        this.releaseOverScrollAnimator = valueAnimatorOfInt;
        this.previousOverscrollAmount = 0;
    }
}
