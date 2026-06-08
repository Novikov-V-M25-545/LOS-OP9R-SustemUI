package com.android.mechanics.view;

import android.animation.ValueAnimator;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spring.SpringState;
import com.android.wm.shell.common.split.DividerView;
import com.android.wm.shell.common.split.DividerView$$ExternalSyntheticLambda1;
import com.android.wm.shell.common.split.MagneticDividerUtils;
import com.google.android.msdl.data.model.MSDLToken;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImperativeComputations$animationFrameDriver$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ ImperativeComputations this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ImperativeComputations imperativeComputations = this.this$0;
        long currentPlayTime = this.$this_apply.getCurrentPlayTime();
        if (!imperativeComputations.isActive) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ViewMotionValue(", imperativeComputations.label, ") is already disposed.").toString());
        }
        imperativeComputations.currentAnimationTimeNanos = currentPlayTime * 1000000;
        Computations.ComputedValues currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics = imperativeComputations.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics();
        SegmentData segmentData = currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.segment;
        DiscontinuityAnimation discontinuityAnimation = currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.animation;
        long j = currentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics.guarantee;
        boolean z = true;
        if (!Intrinsics.areEqual(segmentData.spec, MotionSpec.InitiallyUndefined)) {
            ArrayList arrayList = (ArrayList) imperativeComputations.listeners;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                DividerView$$ExternalSyntheticLambda1 dividerView$$ExternalSyntheticLambda1 = (DividerView$$ExternalSyntheticLambda1) arrayList.get(i);
                ViewMotionValue viewMotionValue = imperativeComputations.motionValue;
                DividerView dividerView = dividerView$$ExternalSyntheticLambda1.f$0;
                DividerView.AnonymousClass1 anonymousClass1 = DividerView.DIVIDER_HEIGHT_PROPERTY;
                dividerView.mSplitLayout.updateDividerBounds((int) viewMotionValue.impl.getComputedOutput(), true);
                Integer num = (Integer) viewMotionValue.impl.computedSemanticState(MagneticDividerUtils.SNAP_POSITION_KEY);
                boolean zEquals = Objects.equals(num, dividerView.mLastHoveredOverSnapPosition);
                if (num != null && !zEquals) {
                    dividerView.mSplitLayout.mMSDLPlayer.playToken(MSDLToken.SWIPE_THRESHOLD_INDICATOR, null);
                }
                dividerView.mLastHoveredOverSnapPosition = num;
            }
            if (imperativeComputations.isAnimatingUninterrupted) {
                imperativeComputations.directMappedVelocity = imperativeComputations.computeDirectMappedVelocity(imperativeComputations.currentAnimationTimeNanos - imperativeComputations.lastFrameTimeNanos);
            } else {
                imperativeComputations.directMappedVelocity = 0.0f;
            }
            boolean computedIsStable = imperativeComputations.getComputedIsStable();
            if (!Intrinsics.areEqual(imperativeComputations.lastSegment, segmentData)) {
                imperativeComputations.lastSegment = segmentData;
                computedIsStable = false;
            }
            if (!GuaranteeState.m874equalsimpl0(imperativeComputations.lastGuaranteeState, j)) {
                imperativeComputations.lastGuaranteeState = j;
                computedIsStable = false;
            }
            if (!Intrinsics.areEqual(imperativeComputations.lastAnimation, discontinuityAnimation)) {
                imperativeComputations.lastAnimation = discontinuityAnimation;
                computedIsStable = false;
            }
            if (!SpringState.m899equalsimpl0(imperativeComputations.lastSpringState, imperativeComputations.m873getCurrentSpringStatecKNkDq8())) {
                imperativeComputations.lastSpringState = imperativeComputations.m873getCurrentSpringStatecKNkDq8();
                computedIsStable = false;
            }
            float f = imperativeComputations.lastInput;
            float f2 = imperativeComputations.currentInput;
            if (f != f2) {
                imperativeComputations.lastInput = f2;
                computedIsStable = false;
            }
            float f3 = imperativeComputations.lastGestureDragOffset;
            DistanceGestureContext distanceGestureContext = imperativeComputations.gestureContext;
            float f4 = distanceGestureContext.dragOffset;
            if (f3 != f4) {
                imperativeComputations.lastGestureDragOffset = f4;
                computedIsStable = false;
            }
            InputDirection inputDirection = imperativeComputations.lastDirection;
            InputDirection inputDirection2 = distanceGestureContext.direction;
            if (inputDirection != inputDirection2) {
                imperativeComputations.lastDirection = inputDirection2;
                z = false;
            } else {
                z = computedIsStable;
            }
            imperativeComputations.lastFrameTimeNanos = imperativeComputations.currentAnimationTimeNanos;
            imperativeComputations.isAnimatingUninterrupted = !z;
        }
        if (z) {
            this.$this_apply.pause();
        }
    }
}
