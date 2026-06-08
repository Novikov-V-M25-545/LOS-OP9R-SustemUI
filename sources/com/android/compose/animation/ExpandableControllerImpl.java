package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel$getTransitionControllerFactory$1;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerImpl {
    public ExpandableControllerImpl$activityController$1 activityControllerForDisposal;
    public ParcelableSnapshotMutableState animatorState$delegate;
    public BorderStroke borderStroke;
    public ParcelableSnapshotMutableState boundsInComposeViewRoot$delegate;
    public Function0 color;
    public View composeViewRoot;
    public long contentColor;
    public ParcelableSnapshotMutableState currentComposeViewInOverlay$delegate;
    public DrawExpandableInOverlayNode currentNodeInOverlay;
    public Density density;
    public ExpandableControllerImpl$expandable$1 expandable;
    public DerivedSnapshotState isAnimating$delegate;
    public ExpandableControllerKt$$ExternalSyntheticLambda0 isComposed;
    public ParcelableSnapshotMutableState isDialogShowing$delegate;
    public LayoutDirection layoutDirection;
    public ParcelableSnapshotMutableState overlay$delegate;
    public Shape shape;
    public CallChipViewModel$getTransitionControllerFactory$1 transitionControllerFactory;

    /* JADX INFO: renamed from: com.android.compose.animation.ExpandableControllerImpl$transitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements TransitionAnimator.Controller {
        public boolean isLaunching;
        public int[] rootLocationOnScreen;
        public /* synthetic */ ExpandableControllerImpl this$0;
        public ViewGroup transitionContainer;

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            char c;
            char c2;
            char c3;
            long j;
            float f;
            Pair pair;
            Float fValueOf = Float.valueOf(0.0f);
            ExpandableControllerImpl expandableControllerImpl = this.this$0;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = expandableControllerImpl.boundsInComposeViewRoot$delegate;
            Rect rect = (Rect) parcelableSnapshotMutableState.getValue();
            Shape shape = expandableControllerImpl.shape;
            float f2 = rect.right;
            float f3 = rect.left;
            float f4 = rect.bottom - rect.top;
            Outline outlineMo45createOutlinePq9zytI = shape.mo45createOutlinePq9zytI((((long) Float.floatToRawIntBits(f2 - f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), expandableControllerImpl.layoutDirection, expandableControllerImpl.density);
            if (outlineMo45createOutlinePq9zytI instanceof Outline.Rectangle) {
                pair = new Pair(fValueOf, fValueOf);
                c = ' ';
                f = f3;
                j = 4294967295L;
                c3 = 0;
                c2 = 1;
            } else {
                if (!(outlineMo45createOutlinePq9zytI instanceof Outline.Rounded)) {
                    throw new IllegalStateException("ExpandableState only supports (rounded) rectangles at the moment.");
                }
                RoundRect roundRect = ((Outline.Rounded) outlineMo45createOutlinePq9zytI).roundRect;
                long j2 = roundRect.topLeftCornerRadius;
                c = ' ';
                long j3 = roundRect.bottomRightCornerRadius;
                c2 = 1;
                c3 = 0;
                long j4 = roundRect.bottomLeftCornerRadius;
                j = 4294967295L;
                long j5 = roundRect.topRightCornerRadius;
                f = f3;
                pair = new Pair(Float.valueOf(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)))), Float.valueOf(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)))));
            }
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            expandableControllerImpl.composeViewRoot.getLocationOnScreen(this.rootLocationOnScreen);
            Rect rect2 = (Rect) parcelableSnapshotMutableState.getValue();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(r0[c3] + rect2.left)) << c) | (((long) Float.floatToRawIntBits(r0[c2] + rect2.top)) & j);
            int i = (int) (jFloatToRawIntBits & j);
            int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat(i));
            int iRoundToInt2 = MathKt.roundToInt(Float.intBitsToFloat(i) + f4);
            int i2 = (int) (jFloatToRawIntBits >> c);
            return new TransitionAnimator.State(iRoundToInt, iRoundToInt2, MathKt.roundToInt(Float.intBitsToFloat(i2)), MathKt.roundToInt((rect.right - f) + Float.intBitsToFloat(i2)), fFloatValue, fFloatValue2);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final ViewGroup getTransitionContainer() {
            return this.transitionContainer;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.isLaunching;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            ExpandableControllerImpl expandableControllerImpl = this.this$0;
            expandableControllerImpl.animatorState$delegate.setValue(null);
            DrawExpandableInOverlayNode drawExpandableInOverlayNode = expandableControllerImpl.currentNodeInOverlay;
            if (drawExpandableInOverlayNode != null) {
                DrawModifierNodeKt.invalidateDraw(drawExpandableInOverlayNode);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            ExpandableControllerImpl expandableControllerImpl = this.this$0;
            TransitionAnimator.State state2 = new TransitionAnimator.State(state.top, state.bottom, state.left, state.right, state.topCornerRadius, state.bottomCornerRadius);
            state2.visible = state.visible;
            expandableControllerImpl.animatorState$delegate.setValue(state2);
            View view = (View) expandableControllerImpl.currentComposeViewInOverlay$delegate.getValue();
            if (view != null) {
                ExpandableKt.measureAndLayoutComposeViewInOverlay(view, state);
            }
            DrawExpandableInOverlayNode drawExpandableInOverlayNode = expandableControllerImpl.currentNodeInOverlay;
            if (drawExpandableInOverlayNode != null) {
                DrawModifierNodeKt.invalidateDraw(drawExpandableInOverlayNode);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void setTransitionContainer(ViewGroup viewGroup) {
            this.transitionContainer = viewGroup;
        }
    }

    public final AnonymousClass1 transitionController() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.rootLocationOnScreen = new int[]{0, 0};
        anonymousClass1.transitionContainer = (ViewGroup) this.composeViewRoot.getRootView();
        anonymousClass1.isLaunching = true;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
