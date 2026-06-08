package com.android.keyguard;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionValues;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.app.animation.Interpolators;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class PinShapeNonHintingView extends LinearLayout implements PinShapeInput {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mDelayedAppend;
    public final Rect mFirstChildVisibleRect;
    public boolean mIsAnimatingReset;
    public final PinShapeAdapter mPinShapeAdapter;
    public int mPosition;
    public final ValueAnimator mValueAnimator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PinShapeViewTransition extends Transition {
        public static void captureValues(TransitionValues transitionValues) {
            Rect rect = new Rect();
            rect.left = transitionValues.view.getLeft();
            rect.top = transitionValues.view.getTop();
            rect.right = transitionValues.view.getRight();
            rect.bottom = transitionValues.view.getBottom();
            transitionValues.values.put("PinShapeViewTransition:bounds", rect);
        }

        @Override // android.transition.Transition
        public final void captureEndValues(TransitionValues transitionValues) {
            if (transitionValues != null) {
                captureValues(transitionValues);
            }
        }

        @Override // android.transition.Transition
        public final void captureStartValues(TransitionValues transitionValues) {
            if (transitionValues != null) {
                captureValues(transitionValues);
            }
        }

        @Override // android.transition.Transition
        public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
            if (viewGroup == null || transitionValues == null || transitionValues2 == null) {
                return null;
            }
            Rect rect = (Rect) transitionValues.values.get("PinShapeViewTransition:bounds");
            Rect rect2 = (Rect) transitionValues2.values.get("PinShapeViewTransition:bounds");
            View view = transitionValues.view;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(160L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
            PinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0 pinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0 = new PinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0();
            pinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0.f$0 = rect;
            pinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0.f$1 = rect2;
            pinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0.f$2 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(pinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.start();
            return valueAnimatorOfFloat;
        }

        @Override // android.transition.Transition
        public final String[] getTransitionProperties() {
            return new String[]{"PinShapeViewTransition:bounds"};
        }
    }

    public PinShapeNonHintingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext().getColor(R.color.materialColorOnTertiaryFixedVariant);
        this.mPosition = 0;
        this.mIsAnimatingReset = false;
        this.mDelayedAppend = 0;
        this.mValueAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mFirstChildVisibleRect = new Rect();
        this.mPinShapeAdapter = new PinShapeAdapter(context);
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void append() {
        if (this.mIsAnimatingReset) {
            this.mDelayedAppend++;
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.password_shape_size);
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        imageView.setImageResource(this.mPinShapeAdapter.getShape(this.mPosition));
        if (imageView.getDrawable() != null) {
            Drawable drawable = imageView.getDrawable();
            Context context = ((LinearLayout) this).mContext;
            int i = PinBouncerConstants.Color.digit;
            drawable.setTint(context.getColor(R.color.materialColorOnTertiaryFixed));
        }
        if (imageView.getDrawable() instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) imageView.getDrawable()).start();
        }
        TransitionManager.beginDelayedTransition(this, new PinShapeViewTransition());
        addView(imageView);
        this.mPosition++;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void delete() {
        if (this.mPosition == 0) {
            Log.e(getClass().getName(), "Trying to delete a non-existent char");
            return;
        }
        if (this.mValueAnimator.isRunning()) {
            this.mValueAnimator.end();
        }
        int i = this.mPosition - 1;
        this.mPosition = i;
        final ImageView imageView = (ImageView) getChildAt(i);
        ValueAnimator valueAnimator = this.mValueAnimator;
        PinShapeNonHintingView$$ExternalSyntheticLambda2 pinShapeNonHintingView$$ExternalSyntheticLambda2 = new PinShapeNonHintingView$$ExternalSyntheticLambda2();
        pinShapeNonHintingView$$ExternalSyntheticLambda2.f$0 = imageView;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(pinShapeNonHintingView$$ExternalSyntheticLambda2);
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.PinShapeNonHintingView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TransitionManager.beginDelayedTransition(PinShapeNonHintingView.this, new PinShapeViewTransition());
                PinShapeNonHintingView.this.removeView(imageView);
            }
        });
        this.mValueAnimator.setDuration(160L);
        this.mValueAnimator.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getChildCount() > 2) {
            boolean z2 = false;
            View childAt = getChildAt(0);
            boolean localVisibleRect = childAt.getLocalVisibleRect(this.mFirstChildVisibleRect);
            Rect rect = this.mFirstChildVisibleRect;
            if (rect.right - rect.left < childAt.getWidth() && childAt.getScaleX() == 1.0f) {
                z2 = true;
            }
            if (!localVisibleRect || z2) {
                setGravity(8388629);
                return;
            }
        }
        setGravity(17);
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void reset() {
        int i = this.mPosition;
        if (i == 0) {
            return;
        }
        float fMin = Math.min(200 / i, 40);
        this.mIsAnimatingReset = true;
        for (int i2 = 0; i2 < i; i2++) {
            PinShapeNonHintingView$$ExternalSyntheticLambda0 pinShapeNonHintingView$$ExternalSyntheticLambda0 = new PinShapeNonHintingView$$ExternalSyntheticLambda0(0);
            pinShapeNonHintingView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            long j = (int) (i2 * fMin);
            postDelayed(pinShapeNonHintingView$$ExternalSyntheticLambda0, j);
            if (i2 == i - 1) {
                PinShapeNonHintingView$$ExternalSyntheticLambda0 pinShapeNonHintingView$$ExternalSyntheticLambda02 = new PinShapeNonHintingView$$ExternalSyntheticLambda0(1);
                pinShapeNonHintingView$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                postDelayed(pinShapeNonHintingView$$ExternalSyntheticLambda02, j);
            }
        }
    }

    @Override // com.android.keyguard.PinShapeInput
    public final View getView() {
        return this;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void setDrawColor(int i) {
    }
}
