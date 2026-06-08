package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.TextPaint;
import android.util.Log;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.TextAnimator;
import com.android.systemui.animation.TextInterpolator;
import com.android.systemui.customization.clocks.TypefaceCache$getVariantCache$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextAnimator {
    public static final String TAG;
    public ValueAnimator animator;
    public final TextAnimator$$ExternalSyntheticLambda0 createAnimator;
    public final FontVariationUtils fontVariationUtils;
    public final TextAnimatorListener listener;
    public final TextInterpolator textInterpolator;
    public final TypefaceCache$getVariantCache$1 typefaceCache;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Animation {
        public static final Animation DISABLED = new Animation(false, 0, null, null, 30);
        public final boolean animate;
        public final long duration;
        public final TimeInterpolator interpolator;
        public final Runnable onAnimationEnd;
        public final long startDelay;

        public Animation(boolean z, long j, TimeInterpolator timeInterpolator, Runnable runnable, int i) {
            j = (i & 4) != 0 ? 300L : j;
            timeInterpolator = (i & 8) != 0 ? Interpolators.LINEAR : timeInterpolator;
            runnable = (i & 16) != 0 ? null : runnable;
            this.animate = z;
            this.startDelay = 0L;
            this.duration = j;
            this.interpolator = timeInterpolator;
            this.onAnimationEnd = runnable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Animation)) {
                return false;
            }
            Animation animation = (Animation) obj;
            return this.animate == animation.animate && this.startDelay == animation.startDelay && this.duration == animation.duration && Intrinsics.areEqual(this.interpolator, animation.interpolator) && Intrinsics.areEqual(this.onAnimationEnd, animation.onAnimationEnd);
        }

        public final int hashCode() {
            int iHashCode = (this.interpolator.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.animate) * 31, 31, this.startDelay), 31, this.duration)) * 31;
            Runnable runnable = this.onAnimationEnd;
            return iHashCode + (runnable == null ? 0 : runnable.hashCode());
        }

        public final String toString() {
            return "Animation(animate=" + this.animate + ", startDelay=" + this.startDelay + ", duration=" + this.duration + ", interpolator=" + this.interpolator + ", onAnimationEnd=" + this.onAnimationEnd + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Style {
        public final Integer color;
        public final String fVar;
        public final Float strokeWidth;
        public final Float textSize;

        public Style(String str, Float f, Integer num, int i) {
            str = (i & 1) != 0 ? null : str;
            f = (i & 2) != 0 ? null : f;
            num = (i & 4) != 0 ? null : num;
            this.fVar = str;
            this.textSize = f;
            this.color = num;
            this.strokeWidth = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Style)) {
                return false;
            }
            Style style = (Style) obj;
            return Intrinsics.areEqual(this.fVar, style.fVar) && Intrinsics.areEqual(this.textSize, style.textSize) && Intrinsics.areEqual(this.color, style.color) && Intrinsics.areEqual(this.strokeWidth, style.strokeWidth);
        }

        public final int hashCode() {
            String str = this.fVar;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Float f = this.textSize;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            Integer num = this.color;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Float f2 = this.strokeWidth;
            return iHashCode3 + (f2 != null ? f2.hashCode() : 0);
        }

        public final String toString() {
            return "Style(fVar=" + this.fVar + ", textSize=" + this.textSize + ", color=" + this.color + ", strokeWidth=" + this.strokeWidth + ")";
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(TextAnimator.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public TextAnimator(Layout layout, TypefaceCache$getVariantCache$1 typefaceCache$getVariantCache$1, TextAnimatorListener textAnimatorListener) {
        this.typefaceCache = typefaceCache$getVariantCache$1;
        this.listener = textAnimatorListener;
        TextInterpolator textInterpolator = new TextInterpolator();
        textInterpolator.typefaceCache = typefaceCache$getVariantCache$1;
        textInterpolator.listener = textAnimatorListener;
        textInterpolator.basePaint = new TextPaint(layout.getPaint());
        textInterpolator.targetPaint = new TextPaint(layout.getPaint());
        textInterpolator.lines = EmptyList.INSTANCE;
        FontCacheImpl fontCacheImpl = typefaceCache$getVariantCache$1.fontCache;
        FontInterpolator fontInterpolator = new FontInterpolator();
        fontInterpolator.fontCache = fontCacheImpl;
        VarHandle.storeStoreFence();
        textInterpolator.fontInterpolator = fontInterpolator;
        textInterpolator.tmpPaint = new TextPaint();
        final int i = 0;
        textInterpolator.tmpPaintForGlyph$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.animation.TextInterpolator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new TextPaint();
                    default:
                        return new TextInterpolator.MutablePositionedGlyph();
                }
            }
        });
        final int i2 = 1;
        textInterpolator.tmpGlyph$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.animation.TextInterpolator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new TextPaint();
                    default:
                        return new TextInterpolator.MutablePositionedGlyph();
                }
            }
        });
        textInterpolator.tmpPositionArray = new float[20];
        textInterpolator.layout = layout;
        textInterpolator.shapedText = "";
        textInterpolator.shapeText(layout);
        VarHandle.storeStoreFence();
        this.textInterpolator = textInterpolator;
        this.createAnimator = new TextAnimator$$ExternalSyntheticLambda0();
        FontVariationUtils fontVariationUtils = new FontVariationUtils();
        fontVariationUtils.mCurrentFVar = "";
        this.fontVariationUtils = fontVariationUtils;
    }

    public final void setTextStyle(Style style, final Animation animation) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final int i = 1;
        setTextStyleInternal(style, animation.animate, true);
        if (!animation.animate) {
            TextInterpolator textInterpolator = this.textInterpolator;
            textInterpolator.progress = 1.0f;
            textInterpolator.linearProgress = 1.0f;
            textInterpolator.rebase();
            TextAnimatorListener textAnimatorListener = this.listener;
            if (textAnimatorListener != null) {
                textAnimatorListener.onInvalidate();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.createAnimator.invoke();
        valueAnimator2.setDuration(300L);
        valueAnimator2.setStartDelay(animation.startDelay);
        valueAnimator2.setDuration(animation.duration);
        valueAnimator2.setInterpolator(animation.interpolator);
        if (animation.onAnimationEnd != null) {
            valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.TextAnimator$buildAnimator$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    switch (i) {
                        case 0:
                            ((TextAnimator) animation).textInterpolator.rebase();
                            break;
                        default:
                            super.onAnimationCancel(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            ((TextAnimator) animation).textInterpolator.rebase();
                            break;
                        default:
                            ((TextAnimator.Animation) animation).onAnimationEnd.run();
                            break;
                    }
                }
            });
        }
        TextAnimator$buildAnimator$1$1 textAnimator$buildAnimator$1$1 = new TextAnimator$buildAnimator$1$1();
        textAnimator$buildAnimator$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(textAnimator$buildAnimator$1$1);
        final int i2 = 0;
        valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.TextAnimator$buildAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                switch (i2) {
                    case 0:
                        ((TextAnimator) this).textInterpolator.rebase();
                        break;
                    default:
                        super.onAnimationCancel(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 0:
                        ((TextAnimator) this).textInterpolator.rebase();
                        break;
                    default:
                        ((TextAnimator.Animation) this).onAnimationEnd.run();
                        break;
                }
            }
        });
        valueAnimator2.start();
        this.animator = valueAnimator2;
    }

    public final void setTextStyleInternal(Style style, boolean z, boolean z2) {
        TextInterpolator textInterpolator = this.textInterpolator;
        if (z) {
            try {
                textInterpolator.rebase();
            } catch (IllegalArgumentException e) {
                if (!z2) {
                    throw e;
                }
                Log.e(TAG, "setTextStyleInternal: Exception caught but retrying. This is usually due to the layout having changed unexpectedly without being notified.", e);
                updateLayout(textInterpolator.layout, -1.0f);
                setTextStyleInternal(style, z, false);
                return;
            }
        }
        Integer num = style.color;
        if (num != null) {
            textInterpolator.targetPaint.setColor(num.intValue());
        }
        Float f = style.textSize;
        if (f != null) {
            textInterpolator.targetPaint.setTextSize(f.floatValue());
        }
        Float f2 = style.strokeWidth;
        if (f2 != null) {
            textInterpolator.targetPaint.setStrokeWidth(f2.floatValue());
        }
        String str = style.fVar;
        if (str != null) {
            textInterpolator.targetPaint.setTypeface(this.typefaceCache.getTypefaceForVariant(str));
        }
        textInterpolator.onTargetPaintModified();
    }

    public final void updateLayout(Layout layout, float f) {
        TextInterpolator textInterpolator = this.textInterpolator;
        textInterpolator.layout = layout;
        textInterpolator.shapeText(layout);
        if (f >= 0.0f) {
            textInterpolator.targetPaint.setTextSize(f);
            textInterpolator.basePaint.setTextSize(f);
            textInterpolator.onTargetPaintModified();
            textInterpolator.updatePositionsAndFonts(textInterpolator.shapeText(textInterpolator.layout, textInterpolator.basePaint), true);
            TextAnimatorListener textAnimatorListener = textInterpolator.listener;
            if (textAnimatorListener != null) {
                textAnimatorListener.onPaintModified();
            }
        }
    }

    public static /* synthetic */ void getCreateAnimator$annotations() {
    }
}
