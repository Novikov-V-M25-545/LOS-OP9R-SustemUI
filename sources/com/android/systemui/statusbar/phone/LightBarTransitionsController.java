package com.android.systemui.statusbar.phone;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.SystemClock;
import android.util.MathUtils;
import android.util.TimeUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.Dumpable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightBarTransitionsController implements Dumpable {
    public DarkIntensityApplier mApplier;
    public Callback mCallback;
    public CommandQueue mCommandQueue;
    public float mDarkIntensity;
    public int mDisplayId;
    public float mDozeAmount;
    public GestureNavigationSettingsObserver mGestureNavigationSettingsObserver;
    public KeyguardStateController mKeyguardStateController;
    public Handler mMainHandler;
    public boolean mNavigationButtonsForcedVisible;
    public float mNextDarkIntensity;
    public float mPendingDarkIntensity;
    public StatusBarStateController mStatusBarStateController;
    public ValueAnimator mTintAnimator;
    public boolean mTintChangePending;
    public boolean mTransitionDeferring;
    public AnonymousClass1 mTransitionDeferringDoneRunnable;
    public long mTransitionDeferringDuration;
    public long mTransitionDeferringStartTime;
    public boolean mTransitionPending;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.LightBarTransitionsController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ LightBarTransitionsController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mTransitionDeferring = false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements CommandQueue.Callbacks, StatusBarStateController.StateListener {
        public WeakReference mSelf;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionCancelled(int i) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController == null || lightBarTransitionsController.mDisplayId != i) {
                return;
            }
            if (lightBarTransitionsController.mTransitionPending && lightBarTransitionsController.mTintChangePending) {
                lightBarTransitionsController.mTintChangePending = false;
                lightBarTransitionsController.animateIconTint(lightBarTransitionsController.mPendingDarkIntensity, 0L, lightBarTransitionsController.mApplier.getTintAnimationDuration());
            }
            lightBarTransitionsController.mTransitionPending = false;
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionPending(int i, boolean z) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController == null || lightBarTransitionsController.mDisplayId != i) {
                return;
            }
            if (!((KeyguardStateControllerImpl) lightBarTransitionsController.mKeyguardStateController).mKeyguardGoingAway || z) {
                lightBarTransitionsController.mTransitionPending = true;
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionStarting(int i, long j, long j2, boolean z) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController != null) {
                AnonymousClass1 anonymousClass1 = lightBarTransitionsController.mTransitionDeferringDoneRunnable;
                Handler handler = lightBarTransitionsController.mMainHandler;
                if (lightBarTransitionsController.mDisplayId == i) {
                    if (!((KeyguardStateControllerImpl) lightBarTransitionsController.mKeyguardStateController).mKeyguardGoingAway || z) {
                        boolean z2 = lightBarTransitionsController.mTransitionPending;
                        if (z2 && lightBarTransitionsController.mTintChangePending) {
                            lightBarTransitionsController.mTintChangePending = false;
                            lightBarTransitionsController.animateIconTint(lightBarTransitionsController.mPendingDarkIntensity, Math.max(0L, j - SystemClock.uptimeMillis()), j2);
                        } else if (z2) {
                            lightBarTransitionsController.mTransitionDeferring = true;
                            lightBarTransitionsController.mTransitionDeferringStartTime = j;
                            lightBarTransitionsController.mTransitionDeferringDuration = j2;
                            handler.removeCallbacks(anonymousClass1);
                            handler.postAtTime(anonymousClass1, j);
                        }
                        lightBarTransitionsController.mTransitionPending = false;
                    }
                }
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController != null) {
                lightBarTransitionsController.mDozeAmount = f2;
                lightBarTransitionsController.mApplier.applyDarkIntensity(MathUtils.lerp(lightBarTransitionsController.mDarkIntensity, 0.0f, f2));
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DarkIntensityApplier {
        void applyDarkIntensity(float f);

        int getTintAnimationDuration();
    }

    public final void animateIconTint(float f, long j, long j2) {
        if (this.mNextDarkIntensity == f) {
            return;
        }
        ValueAnimator valueAnimator = this.mTintAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mNextDarkIntensity = f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mDarkIntensity, f);
        this.mTintAnimator = valueAnimatorOfFloat;
        LightBarTransitionsController$$ExternalSyntheticLambda0 lightBarTransitionsController$$ExternalSyntheticLambda0 = new LightBarTransitionsController$$ExternalSyntheticLambda0();
        lightBarTransitionsController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(lightBarTransitionsController$$ExternalSyntheticLambda0);
        this.mTintAnimator.setDuration(j2);
        this.mTintAnimator.setStartDelay(j);
        this.mTintAnimator.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
        this.mTintAnimator.start();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mTransitionDeferring=");
        printWriter.print(this.mTransitionDeferring);
        if (this.mTransitionDeferring) {
            printWriter.println();
            printWriter.print("   mTransitionDeferringStartTime=");
            printWriter.println(TimeUtils.formatUptime(this.mTransitionDeferringStartTime));
            printWriter.print("   mTransitionDeferringDuration=");
            TimeUtils.formatDuration(this.mTransitionDeferringDuration, printWriter);
            printWriter.println();
        }
        printWriter.print("  mTransitionPending=");
        printWriter.print(this.mTransitionPending);
        printWriter.print(" mTintChangePending=");
        printWriter.println(this.mTintChangePending);
        printWriter.print("  mPendingDarkIntensity=");
        printWriter.print(this.mPendingDarkIntensity);
        printWriter.print(" mDarkIntensity=");
        printWriter.print(this.mDarkIntensity);
        printWriter.print(" mNextDarkIntensity=");
        printWriter.println(this.mNextDarkIntensity);
        printWriter.print(" mAreNavigationButtonForcedVisible=");
        printWriter.println(this.mNavigationButtonsForcedVisible);
    }

    public final void setIconsDark(boolean z, boolean z2) {
        DarkIntensityApplier darkIntensityApplier = this.mApplier;
        if (!z2) {
            float f = z ? 1.0f : 0.0f;
            this.mDarkIntensity = f;
            darkIntensityApplier.applyDarkIntensity(MathUtils.lerp(f, 0.0f, this.mDozeAmount));
            this.mNextDarkIntensity = z ? 1.0f : 0.0f;
            return;
        }
        if (!this.mTransitionPending) {
            if (this.mTransitionDeferring) {
                animateIconTint(z ? 1.0f : 0.0f, Math.max(0L, this.mTransitionDeferringStartTime - SystemClock.uptimeMillis()), this.mTransitionDeferringDuration);
                return;
            } else {
                animateIconTint(z ? 1.0f : 0.0f, 0L, darkIntensityApplier.getTintAnimationDuration());
                return;
            }
        }
        float f2 = z ? 1.0f : 0.0f;
        if (this.mTintChangePending && f2 == this.mPendingDarkIntensity) {
            return;
        }
        this.mTintChangePending = true;
        this.mPendingDarkIntensity = f2;
    }

    public void setNavigationSettingsObserver(GestureNavigationSettingsObserver gestureNavigationSettingsObserver) {
        this.mGestureNavigationSettingsObserver = gestureNavigationSettingsObserver;
        this.mNavigationButtonsForcedVisible = gestureNavigationSettingsObserver.areNavigationButtonForcedVisible();
    }
}
