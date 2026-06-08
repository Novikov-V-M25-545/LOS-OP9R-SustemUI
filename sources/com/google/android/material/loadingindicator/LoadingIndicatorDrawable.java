package com.google.android.material.loadingindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.graphics.shapes.Cubic;
import androidx.graphics.shapes.CubicKt;
import androidx.graphics.shapes.Morph;
import androidx.graphics.shapes.Utils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.loadingindicator.LoadingIndicatorDrawingDelegate;
import com.google.android.material.progressindicator.AnimatorDurationScaleProvider;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingIndicatorDrawable extends Drawable implements Drawable.Callback {
    public int alpha;
    public LoadingIndicatorAnimatorDelegate animatorDelegate;
    public AnimatorDurationScaleProvider animatorDurationScaleProvider;
    public Context context;
    public LoadingIndicatorDrawingDelegate drawingDelegate;
    public Paint paint;
    public LoadingIndicatorSpec specs;
    public Drawable staticDummyDrawable;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Drawable drawable;
        Rect rect = new Rect();
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            int i2 = 0;
            if (this.animatorDurationScaleProvider != null && AnimatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver()) == 0.0f && (drawable = this.staticDummyDrawable) != null) {
                drawable.setBounds(bounds);
                this.staticDummyDrawable.setTint(this.specs.indicatorColors[0]);
                this.staticDummyDrawable.draw(canvas);
                return;
            }
            canvas.save();
            LoadingIndicatorDrawingDelegate loadingIndicatorDrawingDelegate = this.drawingDelegate;
            loadingIndicatorDrawingDelegate.getClass();
            LoadingIndicatorSpec loadingIndicatorSpec = loadingIndicatorDrawingDelegate.specs;
            canvas.translate(bounds.centerX(), bounds.centerY());
            loadingIndicatorSpec.getClass();
            float f = 2.0f;
            canvas.clipRect((-Math.max(loadingIndicatorSpec.containerHeight, loadingIndicatorSpec.indicatorSize)) / 2.0f, (-Math.max(loadingIndicatorSpec.containerWidth, loadingIndicatorSpec.indicatorSize)) / 2.0f, Math.max(loadingIndicatorSpec.containerHeight, loadingIndicatorSpec.indicatorSize) / 2.0f, Math.max(loadingIndicatorSpec.containerWidth, loadingIndicatorSpec.indicatorSize) / 2.0f);
            canvas.rotate(-90.0f);
            LoadingIndicatorDrawingDelegate loadingIndicatorDrawingDelegate2 = this.drawingDelegate;
            Paint paint = this.paint;
            int i3 = this.specs.containerColor;
            int i4 = this.alpha;
            LoadingIndicatorSpec loadingIndicatorSpec2 = loadingIndicatorDrawingDelegate2.specs;
            int i5 = loadingIndicatorSpec2.containerWidth;
            int i6 = loadingIndicatorSpec2.containerHeight;
            float fMin = Math.min(i5, i6) / 2.0f;
            paint.setColor(MaterialColors.compositeARGBWithAlpha(i3, i4));
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawRoundRect(new RectF((-r2) / 2.0f, (-i6) / 2.0f, loadingIndicatorSpec2.containerWidth / 2.0f, i6 / 2.0f), fMin, fMin, paint);
            LoadingIndicatorDrawingDelegate loadingIndicatorDrawingDelegate3 = this.drawingDelegate;
            Paint paint2 = this.paint;
            LoadingIndicatorDrawingDelegate.IndicatorState indicatorState = this.animatorDelegate.indicatorState;
            int i7 = this.alpha;
            loadingIndicatorDrawingDelegate3.getClass();
            paint2.setColor(MaterialColors.compositeARGBWithAlpha(indicatorState.color, i7));
            paint2.setStyle(style);
            canvas.save();
            canvas.rotate(indicatorState.rotationDegree);
            loadingIndicatorDrawingDelegate3.indicatorPath.rewind();
            int iFloor = (int) Math.floor(indicatorState.morphFraction);
            Morph[] morphArr = LoadingIndicatorDrawingDelegate.INDETERMINATE_MORPH_SEQUENCE;
            int length = morphArr.length;
            int i8 = iFloor / length;
            if ((iFloor ^ length) < 0 && i8 * length != iFloor) {
                i8--;
            }
            float f2 = indicatorState.morphFraction - iFloor;
            Morph morph = morphArr[iFloor - (i8 * length)];
            Path path = loadingIndicatorDrawingDelegate3.indicatorPath;
            morph.getClass();
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = ((ArrayList) morph._morphMatch).size();
            Cubic cubic = null;
            int i9 = 0;
            Cubic cubic2 = null;
            while (i9 < size) {
                float[] fArr = new float[8];
                int i10 = i2;
                while (i10 < 8) {
                    fArr[i10] = Utils.interpolate(((Cubic) ((Pair) ((ArrayList) morph._morphMatch).get(i9)).getFirst()).points[i10], ((Cubic) ((Pair) ((ArrayList) morph._morphMatch).get(i9)).getSecond()).points[i10], f2);
                    i10++;
                    i2 = i2;
                    f = f;
                }
                int i11 = i2;
                float f3 = f;
                Cubic cubic3 = new Cubic(fArr);
                if (cubic2 == null) {
                    cubic2 = cubic3;
                }
                if (cubic != null) {
                    listBuilderCreateListBuilder.add(cubic);
                }
                i9++;
                cubic = cubic3;
                i2 = i11;
                f = f3;
            }
            int i12 = i2;
            float f4 = f;
            if (cubic != null && cubic2 != null) {
                float[] fArr2 = cubic.points;
                float f5 = fArr2[i12];
                float f6 = fArr2[1];
                float f7 = fArr2[2];
                float f8 = fArr2[3];
                float f9 = fArr2[4];
                float f10 = fArr2[5];
                float[] fArr3 = cubic2.points;
                listBuilderCreateListBuilder.add(CubicKt.Cubic(f5, f6, f7, f8, f9, f10, fArr3[i12], fArr3[1]));
            }
            ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
            path.rewind();
            int i13 = 1;
            int i14 = i12;
            for (int size2 = listBuilderBuild.getSize(); i14 < size2; size2 = size2) {
                Cubic cubic4 = (Cubic) listBuilderBuild.get(i14);
                if (i13 != 0) {
                    float[] fArr4 = cubic4.points;
                    path.moveTo(fArr4[i12], fArr4[1]);
                    i = i12;
                } else {
                    i = i13;
                }
                float[] fArr5 = cubic4.points;
                path.cubicTo(fArr5[2], fArr5[3], fArr5[4], fArr5[5], cubic4.getAnchor1X(), cubic4.getAnchor1Y());
                i14++;
                i13 = i;
            }
            path.close();
            float f11 = loadingIndicatorDrawingDelegate3.specs.indicatorSize / f4;
            loadingIndicatorDrawingDelegate3.indicatorPathTransform.setScale(f11, f11);
            loadingIndicatorDrawingDelegate3.indicatorPath.transform(loadingIndicatorDrawingDelegate3.indicatorPathTransform);
            canvas.drawPath(loadingIndicatorDrawingDelegate3.indicatorPath, paint2);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.alpha;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.drawingDelegate.specs;
        return Math.max(loadingIndicatorSpec.containerWidth, loadingIndicatorSpec.indicatorSize);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.drawingDelegate.specs;
        return Math.max(loadingIndicatorSpec.containerHeight, loadingIndicatorSpec.indicatorSize);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.alpha != i) {
            this.alpha = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setStaticDummyDrawable(Drawable drawable) {
        this.staticDummyDrawable = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return setVisible(z, z2, z);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final boolean setVisible(boolean z, boolean z2, boolean z3) {
        boolean visible = super.setVisible(z, z2);
        LoadingIndicatorAnimatorDelegate loadingIndicatorAnimatorDelegate = this.animatorDelegate;
        ObjectAnimator objectAnimator = loadingIndicatorAnimatorDelegate.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        SpringAnimation springAnimation = loadingIndicatorAnimatorDelegate.springAnimation;
        if (springAnimation != null) {
            springAnimation.skipToEnd();
        }
        if (!z || !z3 || (this.animatorDurationScaleProvider != null && AnimatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver()) == 0.0f)) {
            return visible;
        }
        final LoadingIndicatorAnimatorDelegate loadingIndicatorAnimatorDelegate2 = this.animatorDelegate;
        if (loadingIndicatorAnimatorDelegate2.springAnimation == null) {
            SpringAnimation springAnimation2 = new SpringAnimation(loadingIndicatorAnimatorDelegate2, LoadingIndicatorAnimatorDelegate.MORPH_FACTOR);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(200.0f);
            springForce.setDampingRatio(0.6f);
            springAnimation2.mSpring = springForce;
            springAnimation2.setMinimumVisibleChange(0.01f);
            loadingIndicatorAnimatorDelegate2.springAnimation = springAnimation2;
        }
        if (loadingIndicatorAnimatorDelegate2.animator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(loadingIndicatorAnimatorDelegate2, LoadingIndicatorAnimatorDelegate.ANIMATION_FRACTION, 0.0f, 1.0f);
            loadingIndicatorAnimatorDelegate2.animator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(650L);
            loadingIndicatorAnimatorDelegate2.animator.setInterpolator(null);
            loadingIndicatorAnimatorDelegate2.animator.setRepeatCount(-1);
            loadingIndicatorAnimatorDelegate2.animator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.loadingindicator.LoadingIndicatorAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    LoadingIndicatorAnimatorDelegate loadingIndicatorAnimatorDelegate3 = LoadingIndicatorAnimatorDelegate.this;
                    SpringAnimation springAnimation3 = loadingIndicatorAnimatorDelegate3.springAnimation;
                    int i = loadingIndicatorAnimatorDelegate3.morphFactorTarget + 1;
                    loadingIndicatorAnimatorDelegate3.morphFactorTarget = i;
                    springAnimation3.animateToFinalPosition(i);
                }
            });
        }
        loadingIndicatorAnimatorDelegate2.morphFactorTarget = 1;
        loadingIndicatorAnimatorDelegate2.setMorphFactor(0.0f);
        loadingIndicatorAnimatorDelegate2.indicatorState.color = loadingIndicatorAnimatorDelegate2.specs.indicatorColors[0];
        loadingIndicatorAnimatorDelegate2.springAnimation.animateToFinalPosition(loadingIndicatorAnimatorDelegate2.morphFactorTarget);
        loadingIndicatorAnimatorDelegate2.animator.start();
        return visible;
    }
}
