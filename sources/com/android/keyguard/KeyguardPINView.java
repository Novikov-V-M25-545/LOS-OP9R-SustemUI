package com.android.keyguard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardInputView;
import com.android.settingslib.animation.DisappearAnimationUtils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardPINView extends KeyguardPinBasedInputView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAlreadyUsingSplitBouncer;
    public final ValueAnimator mAppearAnimator;
    public View mBouncerMessageArea;
    public ConstraintLayout mContainerConstraintLayout;
    public MotionLayout mContainerMotionLayout;
    public final List mDefaultNumbers;
    public final DisappearAnimationUtils mDisappearAnimationUtils;
    public final DisappearAnimationUtils mDisappearAnimationUtilsLocked;
    public final int mDisappearYTranslation;
    public boolean mIsSmallLockScreenLandscapeEnabled;
    public int mLastDevicePosture;
    public List mNumbers;
    public boolean mScramblePin;
    public View[][] mViews;
    public final int mYTrans;
    public final int mYTransOffset;

    public KeyguardPINView(Context context) {
        this(context, null);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView
    public final int getNumberIndex(int i) {
        return this.mScramblePin ? (this.mNumbers.indexOf(Integer.valueOf(i)) + 1) % this.mNumbers.size() : i;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getPasswordTextViewId() {
        return R.id.pinEntry;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getWrongPasswordStringId() {
        return R.string.kg_wrong_pin;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        updateMargins$1();
    }

    public final void onDevicePostureChanged(int i) {
        if (this.mLastDevicePosture == i) {
            return;
        }
        this.mLastDevicePosture = i;
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            boolean z = i == 1 && getResources().getConfiguration().orientation == 2 && getResources().getBoolean(R.bool.update_bouncer_constraints);
            if (this.mAlreadyUsingSplitBouncer != z) {
                updateConstraints(z);
            }
        }
        updateMargins$1();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView, com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mBouncerMessageArea = findViewById(R.id.bouncer_message_area);
        this.mViews = new View[][]{new View[]{findViewById(R.id.row0), null, null}, new View[]{findViewById(R.id.key1), findViewById(R.id.key2), findViewById(R.id.key3)}, new View[]{findViewById(R.id.key4), findViewById(R.id.key5), findViewById(R.id.key6)}, new View[]{findViewById(R.id.key7), findViewById(R.id.key8), findViewById(R.id.key9)}, new View[]{findViewById(R.id.delete_button), findViewById(R.id.key0), findViewById(R.id.key_enter)}, new View[]{null, this.mEcaView, null}};
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void startAppearAnimation() {
        setAlpha(1.0f);
        setTranslationY(0.0f);
        if (this.mAppearAnimator.isRunning()) {
            this.mAppearAnimator.cancel();
        }
        this.mAppearAnimator.setDuration(650L);
        ValueAnimator valueAnimator = this.mAppearAnimator;
        KeyguardPINView$$ExternalSyntheticLambda1 keyguardPINView$$ExternalSyntheticLambda1 = new KeyguardPINView$$ExternalSyntheticLambda1();
        keyguardPINView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(keyguardPINView$$ExternalSyntheticLambda1);
        this.mAppearAnimator.addListener(new KeyguardInputView.AnonymousClass1(19));
        this.mAppearAnimator.start();
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void updateConstraints(boolean z) {
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            this.mAlreadyUsingSplitBouncer = z;
            if (z) {
                this.mContainerMotionLayout.jumpToState(R.id.split_constraints);
                this.mContainerMotionLayout.setMaxWidth(Integer.MAX_VALUE);
                return;
            }
            if (this.mLastDevicePosture == 2 && ((LinearLayout) this).mContext.getResources().getConfiguration().orientation == 1) {
                this.mContainerMotionLayout.jumpToState(R.id.half_folded_single_constraints);
            } else {
                this.mContainerMotionLayout.jumpToState(R.id.single_constraints);
            }
            this.mContainerMotionLayout.setMaxWidth(getResources().getDimensionPixelSize(R.dimen.keyguard_security_width));
        }
    }

    public final void updateMargins$1() {
        int dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.num_pad_entry_row_margin_bottom);
        int dimensionPixelSize2 = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.num_pad_key_margin_end);
        String string = ((LinearLayout) this).mContext.getResources().getString(R.string.num_pad_key_ratio);
        for (int i = 1; i < 5; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                View view = this.mViews[i][i2];
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
                layoutParams.dimensionRatio = string;
                if (i != 4) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dimensionPixelSize;
                }
                if (i2 != 2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimensionPixelSize2;
                }
                view.setLayoutParams(layoutParams);
            }
        }
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            if (this.mAlreadyUsingSplitBouncer) {
                return;
            }
            int i3 = (this.mLastDevicePosture == 2 && ((LinearLayout) this).mContext.getResources().getConfiguration().orientation == 1) ? R.id.half_folded_single_constraints : R.id.single_constraints;
            MotionLayout motionLayout = this.mContainerMotionLayout;
            if (motionLayout.mCurrentState != i3) {
                motionLayout.transitionToState(i3);
                return;
            }
            return;
        }
        float f = ((LinearLayout) this).mContext.getResources().getFloat(R.dimen.half_opened_bouncer_height_ratio);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.mContainerConstraintLayout);
        if (this.mLastDevicePosture != 2) {
            f = 0.0f;
        }
        constraintSet.setGuidelinePercent(R.id.pin_pad_top_guideline, f);
        constraintSet.applyTo(this.mContainerConstraintLayout);
    }

    public final void updatePinScrambling(boolean z) {
        int i;
        if (z || z != this.mScramblePin) {
            this.mScramblePin = z;
            if (z) {
                Collections.shuffle(this.mNumbers);
            } else {
                this.mNumbers = new ArrayList(this.mDefaultNumbers);
            }
            ArrayList arrayList = new ArrayList();
            int i2 = 1;
            while (true) {
                i = 0;
                if (i2 >= 5) {
                    break;
                }
                while (i < 3) {
                    View view = this.mViews[i2][i];
                    if (view instanceof NumPadKey) {
                        arrayList.add((NumPadKey) view);
                    }
                    i++;
                }
                i2++;
            }
            while (i < this.mNumbers.size()) {
                NumPadKey numPadKey = (NumPadKey) arrayList.get(i);
                numPadKey.mDigit = ((Integer) this.mNumbers.get(i)).intValue();
                numPadKey.updateText();
                i++;
            }
        }
    }

    public KeyguardPINView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAppearAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAlreadyUsingSplitBouncer = false;
        this.mIsSmallLockScreenLandscapeEnabled = false;
        this.mLastDevicePosture = 0;
        this.mNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        this.mDefaultNumbers = List.of(r1.toArray(new Integer[0]));
        this.mDisappearAnimationUtils = new DisappearAnimationUtils(context, 125L, 0.6f, 0.45f, AnimationUtils.loadInterpolator(((LinearLayout) this).mContext, android.R.interpolator.fast_out_linear_in));
        this.mDisappearAnimationUtilsLocked = new DisappearAnimationUtils(context, 187L, 0.6f, 0.45f, AnimationUtils.loadInterpolator(((LinearLayout) this).mContext, android.R.interpolator.fast_out_linear_in));
        this.mDisappearYTranslation = getResources().getDimensionPixelSize(R.dimen.disappear_y_translation);
        this.mYTrans = getResources().getDimensionPixelSize(R.dimen.pin_view_trans_y_entry);
        this.mYTransOffset = getResources().getDimensionPixelSize(R.dimen.pin_view_trans_y_entry_offset);
    }
}
