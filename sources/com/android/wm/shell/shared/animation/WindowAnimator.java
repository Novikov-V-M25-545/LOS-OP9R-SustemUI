package com.android.wm.shell.shared.animation;

import android.animation.PointFEvaluator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.TransitionInfo;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowAnimator {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BoundsAnimationParams {
        public final AnimationBounds animBounds;
        public final long durationMs;
        public final float endOffsetYDp;
        public final float endScale;
        public final Interpolator interpolator;
        public final float startScale;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnimationBounds {
            public static final /* synthetic */ AnimationBounds[] $VALUES;
            public static final AnimationBounds END;
            public static final AnimationBounds START;

            static {
                AnimationBounds animationBounds = new AnimationBounds("START", 0);
                START = animationBounds;
                AnimationBounds animationBounds2 = new AnimationBounds("END", 1);
                END = animationBounds2;
                AnimationBounds[] animationBoundsArr = {animationBounds, animationBounds2};
                $VALUES = animationBoundsArr;
                EnumEntriesKt.enumEntries(animationBoundsArr);
            }

            public static AnimationBounds valueOf(String str) {
                return (AnimationBounds) Enum.valueOf(AnimationBounds.class, str);
            }

            public static AnimationBounds[] values() {
                return (AnimationBounds[]) $VALUES.clone();
            }
        }

        public BoundsAnimationParams(long j, Interpolator interpolator, AnimationBounds animationBounds, int i) {
            float f = (i & 4) != 0 ? 0.0f : 12.0f;
            float f2 = (i & 16) != 0 ? 1.0f : 0.97f;
            animationBounds = (i & 64) != 0 ? AnimationBounds.END : animationBounds;
            this.durationMs = j;
            this.endOffsetYDp = f;
            this.startScale = 1.0f;
            this.endScale = f2;
            this.interpolator = interpolator;
            this.animBounds = animationBounds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BoundsAnimationParams)) {
                return false;
            }
            BoundsAnimationParams boundsAnimationParams = (BoundsAnimationParams) obj;
            return this.durationMs == boundsAnimationParams.durationMs && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.endOffsetYDp, boundsAnimationParams.endOffsetYDp) == 0 && Float.compare(this.startScale, boundsAnimationParams.startScale) == 0 && Float.compare(this.endScale, boundsAnimationParams.endScale) == 0 && Intrinsics.areEqual(this.interpolator, boundsAnimationParams.interpolator) && this.animBounds == boundsAnimationParams.animBounds;
        }

        public final int hashCode() {
            return this.animBounds.hashCode() + ((this.interpolator.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Long.hashCode(this.durationMs) * 31, 0.0f, 31), this.endOffsetYDp, 31), this.startScale, 31), this.endScale, 31)) * 31);
        }

        public final String toString() {
            return "BoundsAnimationParams(durationMs=" + this.durationMs + ", startOffsetYDp=0.0, endOffsetYDp=" + this.endOffsetYDp + ", startScale=" + this.startScale + ", endScale=" + this.endScale + ", interpolator=" + this.interpolator + ", animBounds=" + this.animBounds + ")";
        }
    }

    public static ValueAnimator createBoundsAnimator(DisplayMetrics displayMetrics, BoundsAnimationParams boundsAnimationParams, TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        Rect startAbsBounds;
        int iOrdinal = boundsAnimationParams.animBounds.ordinal();
        if (iOrdinal == 0) {
            startAbsBounds = change.getStartAbsBounds();
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            startAbsBounds = change.getEndAbsBounds();
        }
        startAbsBounds.getClass();
        PointF position = getPosition(displayMetrics, startAbsBounds, boundsAnimationParams.startScale, 0.0f);
        SurfaceControl leash = change.getLeash();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new PointFEvaluator(), position, getPosition(displayMetrics, startAbsBounds, boundsAnimationParams.endScale, boundsAnimationParams.endOffsetYDp));
        valueAnimatorOfObject.setDuration(boundsAnimationParams.durationMs);
        valueAnimatorOfObject.setInterpolator(boundsAnimationParams.interpolator);
        WindowAnimator$createBoundsAnimator$1$1 windowAnimator$createBoundsAnimator$1$1 = new WindowAnimator$createBoundsAnimator$1$1();
        windowAnimator$createBoundsAnimator$1$1.$boundsAnimDef = boundsAnimationParams;
        windowAnimator$createBoundsAnimator$1$1.$transaction = transaction;
        windowAnimator$createBoundsAnimator$1$1.$leash = leash;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(windowAnimator$createBoundsAnimator$1$1);
        return valueAnimatorOfObject;
    }

    public static PointF getPosition(DisplayMetrics displayMetrics, Rect rect, float f, float f2) {
        PointF pointF = new PointF(rect.left, rect.top);
        if (0.0f > f || f > 1.0f) {
            throw new IllegalStateException("Check failed.");
        }
        float f3 = 1 - f;
        float f4 = 2;
        pointF.offset((rect.width() * f3) / f4, (rect.height() * f3) / f4);
        pointF.offset(0.0f, (int) TypedValue.applyDimension(1, f2, displayMetrics));
        return pointF;
    }
}
