package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.core.content.res.ResourcesCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import com.google.android.material.resources.MaterialResources;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressIndicator extends BaseProgressIndicator {
    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final BaseProgressIndicatorSpec createSpec(Context context, AttributeSet attributeSet) {
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = new CircularProgressIndicatorSpec(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        ThemeEnforcement.checkCompatibleTheme(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int[] iArr = R$styleable.CircularProgressIndicator;
        ThemeEnforcement.checkTextAppearance(context, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        circularProgressIndicatorSpec.indeterminateAnimationType = typedArrayObtainStyledAttributes.getInt(0, 0);
        circularProgressIndicatorSpec.indicatorSize = Math.max(MaterialResources.getDimensionPixelSize(context, typedArrayObtainStyledAttributes, 4, dimensionPixelSize), circularProgressIndicatorSpec.trackThickness * 2);
        circularProgressIndicatorSpec.indicatorInset = MaterialResources.getDimensionPixelSize(context, typedArrayObtainStyledAttributes, 3, dimensionPixelSize2);
        circularProgressIndicatorSpec.indicatorDirection = typedArrayObtainStyledAttributes.getInt(2, 0);
        circularProgressIndicatorSpec.indeterminateTrackVisible = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        circularProgressIndicatorSpec.validateSpec();
        return circularProgressIndicatorSpec;
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        IndeterminateAnimatorDelegate indeterminateAnimatorDelegate;
        super(context, attributeSet, i, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        CircularDrawingDelegate circularDrawingDelegate = new CircularDrawingDelegate((CircularProgressIndicatorSpec) this.spec);
        circularDrawingDelegate.arcBounds = new RectF();
        circularDrawingDelegate.endPoints = new Pair(new DrawingDelegate.PathPoint(), new DrawingDelegate.PathPoint());
        VarHandle.storeStoreFence();
        Context context2 = getContext();
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        if (circularProgressIndicatorSpec.indeterminateAnimationType == 1) {
            CircularIndeterminateRetreatAnimatorDelegate circularIndeterminateRetreatAnimatorDelegate = new CircularIndeterminateRetreatAnimatorDelegate(1);
            circularIndeterminateRetreatAnimatorDelegate.indicatorColorIndexOffset = 0;
            circularIndeterminateRetreatAnimatorDelegate.animatorCompleteCallback = null;
            circularIndeterminateRetreatAnimatorDelegate.baseSpec = circularProgressIndicatorSpec;
            circularIndeterminateRetreatAnimatorDelegate.standardInterpolator = MotionUtils.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, CircularIndeterminateRetreatAnimatorDelegate.DEFAULT_INTERPOLATOR);
            VarHandle.storeStoreFence();
            indeterminateAnimatorDelegate = circularIndeterminateRetreatAnimatorDelegate;
        } else {
            CircularIndeterminateAdvanceAnimatorDelegate circularIndeterminateAdvanceAnimatorDelegate = new CircularIndeterminateAdvanceAnimatorDelegate(1);
            circularIndeterminateAdvanceAnimatorDelegate.indicatorColorIndexOffset = 0;
            circularIndeterminateAdvanceAnimatorDelegate.animatorCompleteCallback = null;
            circularIndeterminateAdvanceAnimatorDelegate.baseSpec = circularProgressIndicatorSpec;
            circularIndeterminateAdvanceAnimatorDelegate.interpolator = new FastOutSlowInInterpolator();
            VarHandle.storeStoreFence();
            indeterminateAnimatorDelegate = circularIndeterminateAdvanceAnimatorDelegate;
        }
        IndeterminateDrawable indeterminateDrawable = new IndeterminateDrawable(context2, circularProgressIndicatorSpec, circularDrawingDelegate, indeterminateAnimatorDelegate);
        Resources resources = context2.getResources();
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        vectorDrawableCompat.mDelegateDrawable = resources.getDrawable(R.drawable.indeterminate_static, null);
        indeterminateDrawable.setStaticDummyDrawable(vectorDrawableCompat);
        setIndeterminateDrawable(indeterminateDrawable);
        setProgressDrawable(new DeterminateDrawable(getContext(), (CircularProgressIndicatorSpec) this.spec, circularDrawingDelegate));
    }
}
