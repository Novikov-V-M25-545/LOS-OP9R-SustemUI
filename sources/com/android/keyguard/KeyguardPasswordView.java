package com.android.keyguard;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.TextViewInputDisabler;
import com.android.systemui.DejankUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardPasswordView extends KeyguardAbsKeyInputView {
    public static final int[] DISABLE_STATE_SET = {-16842910};
    public static final int[] ENABLE_STATE_SET = {R.attr.state_enabled};
    public boolean mAlreadyUsingSplitBouncer;
    public MotionLayout mContainerMotionLayout;
    public KeyguardSecurityContainer$$ExternalSyntheticLambda4 mDisappearAnimationListener;
    public boolean mIsLockScreenLandscapeEnabled;
    public int mLastDevicePosture;
    public TextView mPasswordEntry;
    public TextViewInputDisabler mPasswordEntryDisabler;

    public KeyguardPasswordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAlreadyUsingSplitBouncer = false;
        this.mIsLockScreenLandscapeEnabled = false;
        this.mLastDevicePosture = 0;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final LockscreenCredential getEnteredCredential() {
        return LockscreenCredential.createPasswordOrNone(this.mPasswordEntry.getText());
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getPasswordTextViewId() {
        throw null;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getPromptReasonStringRes(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return com.android.wm.shell.R.string.kg_prompt_reason_restart_password;
        }
        if (i == 2) {
            return com.android.wm.shell.R.string.kg_prompt_reason_timeout_password;
        }
        if (i == 3) {
            return com.android.wm.shell.R.string.kg_prompt_reason_device_admin;
        }
        if (i == 4) {
            return com.android.wm.shell.R.string.kg_prompt_after_user_lockdown_password;
        }
        if (i == 16) {
            return com.android.wm.shell.R.string.kg_prompt_after_update_password;
        }
        switch (i) {
        }
        return com.android.wm.shell.R.string.kg_prompt_reason_timeout_password;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getWrongPasswordStringId() {
        return com.android.wm.shell.R.string.kg_wrong_password;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (!this.mPasswordEntry.isFocused() && isVisibleToUser()) {
            this.mPasswordEntry.requestFocus();
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    public final void onDevicePostureChanged(int i) {
        if (this.mLastDevicePosture == i) {
            return;
        }
        this.mLastDevicePosture = i;
        if (this.mIsLockScreenLandscapeEnabled) {
            boolean z = i == 1 && getResources().getConfiguration().orientation == 2 && getResources().getBoolean(com.android.wm.shell.R.bool.update_bouncer_constraints);
            if (this.mAlreadyUsingSplitBouncer != z) {
                updateConstraints(z);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mPasswordEntry = (TextView) findViewById(com.android.wm.shell.R.id.passwordEntry);
        this.mPasswordEntryDisabler = new TextViewInputDisabler(this.mPasswordEntry);
        if (ActivityManager.isRunningInTestHarness()) {
            this.mPasswordEntry.setCursorVisible(false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        return this.mPasswordEntry.requestFocus(i, rect);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (isVisibleToUser()) {
                KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda0 = new KeyguardPasswordView$$ExternalSyntheticLambda0(0);
                keyguardPasswordView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                post(keyguardPasswordView$$ExternalSyntheticLambda0);
                return;
            }
            KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda02 = new KeyguardPasswordView$$ExternalSyntheticLambda0(1);
            keyguardPasswordView$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            post(keyguardPasswordView$$ExternalSyntheticLambda02);
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final void resetPasswordText(boolean z, boolean z2) {
        this.mPasswordEntry.setText("");
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final void setPasswordEntryEnabled(boolean z) {
        this.mPasswordEntry.setBackgroundTintList(ColorStateList.valueOf(this.mPasswordEntry.getTextColors().getColorForState(z ? ENABLE_STATE_SET : DISABLE_STATE_SET, 0)));
        this.mPasswordEntry.setCursorVisible(z);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final void setPasswordEntryInputEnabled(boolean z) {
        this.mPasswordEntryDisabler.setInputEnabled(z);
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void startAppearAnimation() {
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(300L).start();
        setTranslationY(0.0f);
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final boolean startDisappearAnimation(Runnable runnable) {
        WindowInsetsController windowInsetsController = getWindowInsetsController();
        int iIme = WindowInsets.Type.ime();
        Interpolator interpolator = Interpolators.LINEAR;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$finishRunnable = runnable;
        VarHandle.storeStoreFence();
        windowInsetsController.controlWindowInsetsAnimation(iIme, 100L, interpolator, null, anonymousClass1);
        return true;
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void updateConstraints(boolean z) {
        this.mAlreadyUsingSplitBouncer = z;
        if (z) {
            this.mContainerMotionLayout.jumpToState(com.android.wm.shell.R.id.split_constraints);
            this.mContainerMotionLayout.setMaxWidth(Integer.MAX_VALUE);
        } else {
            this.mContainerMotionLayout.jumpToState(com.android.wm.shell.R.id.single_constraints);
            this.mContainerMotionLayout.setMaxWidth(getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.keyguard_security_width));
        }
    }

    public KeyguardPasswordView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardPasswordView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WindowInsetsAnimationControlListener {
        public /* synthetic */ KeyguardPasswordView this$0;
        public /* synthetic */ Runnable val$finishRunnable;

        @Override // android.view.WindowInsetsAnimationControlListener
        public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
            KeyguardPasswordView keyguardPasswordView = this.this$0;
            KeyguardPasswordViewController$$ExternalSyntheticLambda3 keyguardPasswordViewController$$ExternalSyntheticLambda3 = keyguardPasswordView.mOnFinishImeAnimationRunnable;
            if (keyguardPasswordViewController$$ExternalSyntheticLambda3 != null) {
                keyguardPasswordViewController$$ExternalSyntheticLambda3.run();
                keyguardPasswordView.mOnFinishImeAnimationRunnable = null;
            }
            this.val$finishRunnable.run();
        }

        @Override // android.view.WindowInsetsAnimationControlListener
        public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            KeyguardPasswordView$1$$ExternalSyntheticLambda0 keyguardPasswordView$1$$ExternalSyntheticLambda0 = new KeyguardPasswordView$1$$ExternalSyntheticLambda0();
            keyguardPasswordView$1$$ExternalSyntheticLambda0.f$0 = this;
            keyguardPasswordView$1$$ExternalSyntheticLambda0.f$1 = windowInsetsAnimationController;
            keyguardPasswordView$1$$ExternalSyntheticLambda0.f$2 = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(keyguardPasswordView$1$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.addListener(new C00351(windowInsetsAnimationController));
            valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_LINEAR_IN);
            valueAnimatorOfFloat.start();
        }

        /* JADX INFO: renamed from: com.android.keyguard.KeyguardPasswordView$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00351 extends AnimatorListenerAdapter {
            public final /* synthetic */ WindowInsetsAnimationController val$controller;

            public C00351(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.val$controller = windowInsetsAnimationController;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                WindowInsetsAnimationController windowInsetsAnimationController = this.val$controller;
                Runnable runnable = AnonymousClass1.this.val$finishRunnable;
                KeyguardPasswordView$1$1$$ExternalSyntheticLambda0 keyguardPasswordView$1$1$$ExternalSyntheticLambda0 = new KeyguardPasswordView$1$1$$ExternalSyntheticLambda0();
                keyguardPasswordView$1$1$$ExternalSyntheticLambda0.f$0 = this;
                keyguardPasswordView$1$1$$ExternalSyntheticLambda0.f$1 = windowInsetsAnimationController;
                keyguardPasswordView$1$1$$ExternalSyntheticLambda0.f$2 = runnable;
                VarHandle.storeStoreFence();
                DejankUtils.postAfterTraversal(keyguardPasswordView$1$1$$ExternalSyntheticLambda0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        @Override // android.view.WindowInsetsAnimationControlListener
        public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        }
    }
}
