package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.util.ObjectsCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LinearProgressIndicator extends BaseProgressIndicator {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final BaseProgressIndicatorSpec createSpec(Context context, AttributeSet attributeSet) {
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = new LinearProgressIndicatorSpec(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        ThemeEnforcement.checkCompatibleTheme(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr = R$styleable.LinearProgressIndicator;
        ThemeEnforcement.checkTextAppearance(context, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        linearProgressIndicatorSpec.indeterminateAnimationType = typedArrayObtainStyledAttributes.getInt(0, 1);
        int i = typedArrayObtainStyledAttributes.getInt(1, 0);
        linearProgressIndicatorSpec.indicatorDirection = i;
        linearProgressIndicatorSpec.trackStopIndicatorSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            linearProgressIndicatorSpec.trackStopIndicatorPadding = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(2);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                linearProgressIndicatorSpec.trackInnerCornerRadius = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayObtainStyledAttributes.getResources().getDisplayMetrics()), linearProgressIndicatorSpec.trackThickness / 2);
                linearProgressIndicatorSpec.useRelativeTrackInnerCornerRadius = false;
                linearProgressIndicatorSpec.hasInnerCornerRadius = true;
            } else if (i2 == 6) {
                linearProgressIndicatorSpec.trackInnerCornerRadiusFraction = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                linearProgressIndicatorSpec.useRelativeTrackInnerCornerRadius = true;
                linearProgressIndicatorSpec.hasInnerCornerRadius = true;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        linearProgressIndicatorSpec.validateSpec();
        linearProgressIndicatorSpec.drawHorizontallyInverse = i == 1;
        return linearProgressIndicatorSpec;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.spec;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) baseProgressIndicatorSpec;
        boolean z2 = true;
        if (((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorDirection != 1 && ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) this.spec).indicatorDirection != 2) && (getLayoutDirection() != 0 || ((LinearProgressIndicatorSpec) this.spec).indicatorDirection != 3))) {
            z2 = false;
        }
        linearProgressIndicatorSpec.drawHorizontallyInverse = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingRight = i - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i2 - (getPaddingBottom() + getPaddingTop());
        IndeterminateDrawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        DeterminateDrawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final void setProgressCompat(int i) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.spec;
        if (baseProgressIndicatorSpec != null && ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).indeterminateAnimationType == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        IndeterminateAnimatorDelegate indeterminateAnimatorDelegate;
        super(context, attributeSet, i, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        LinearDrawingDelegate linearDrawingDelegate = new LinearDrawingDelegate((LinearProgressIndicatorSpec) this.spec);
        linearDrawingDelegate.trackLength = 300.0f;
        linearDrawingDelegate.endPoints = new Pair(new DrawingDelegate.PathPoint(), new DrawingDelegate.PathPoint());
        Context context2 = getContext();
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        if (linearProgressIndicatorSpec.indeterminateAnimationType == 0) {
            LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = new LinearIndeterminateContiguousAnimatorDelegate(3);
            linearIndeterminateContiguousAnimatorDelegate.newIndicatorColorIndex = 1;
            linearIndeterminateContiguousAnimatorDelegate.baseSpec = linearProgressIndicatorSpec;
            linearIndeterminateContiguousAnimatorDelegate.interpolator = new FastOutSlowInInterpolator();
            VarHandle.storeStoreFence();
            indeterminateAnimatorDelegate = linearIndeterminateContiguousAnimatorDelegate;
        } else {
            LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = new LinearIndeterminateDisjointAnimatorDelegate(2);
            linearIndeterminateDisjointAnimatorDelegate.indicatorColorIndex = 0;
            linearIndeterminateDisjointAnimatorDelegate.animatorCompleteCallback = null;
            linearIndeterminateDisjointAnimatorDelegate.baseSpec = linearProgressIndicatorSpec;
            Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context2, R.anim.linear_indeterminate_line1_head_interpolator);
            ObjectsCompat.requireNonNull(interpolatorLoadInterpolator, "Failed to parse interpolator, no start tag found");
            Interpolator interpolatorLoadInterpolator2 = AnimationUtils.loadInterpolator(context2, R.anim.linear_indeterminate_line1_tail_interpolator);
            ObjectsCompat.requireNonNull(interpolatorLoadInterpolator2, "Failed to parse interpolator, no start tag found");
            Interpolator interpolatorLoadInterpolator3 = AnimationUtils.loadInterpolator(context2, R.anim.linear_indeterminate_line2_head_interpolator);
            ObjectsCompat.requireNonNull(interpolatorLoadInterpolator3, "Failed to parse interpolator, no start tag found");
            Interpolator interpolatorLoadInterpolator4 = AnimationUtils.loadInterpolator(context2, R.anim.linear_indeterminate_line2_tail_interpolator);
            ObjectsCompat.requireNonNull(interpolatorLoadInterpolator4, "Failed to parse interpolator, no start tag found");
            linearIndeterminateDisjointAnimatorDelegate.interpolatorArray = new Interpolator[]{interpolatorLoadInterpolator, interpolatorLoadInterpolator2, interpolatorLoadInterpolator3, interpolatorLoadInterpolator4};
            VarHandle.storeStoreFence();
            indeterminateAnimatorDelegate = linearIndeterminateDisjointAnimatorDelegate;
        }
        setIndeterminateDrawable(new IndeterminateDrawable(context2, linearProgressIndicatorSpec, linearDrawingDelegate, indeterminateAnimatorDelegate));
        setProgressDrawable(new DeterminateDrawable(getContext(), (LinearProgressIndicatorSpec) this.spec, linearDrawingDelegate));
    }
}
