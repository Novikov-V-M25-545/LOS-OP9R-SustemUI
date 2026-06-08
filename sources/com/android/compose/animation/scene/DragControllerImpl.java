package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.ui.util.SpaceVectorConverter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragControllerImpl implements NestedDraggable.Controller, SpaceVectorConverter {
    public /* synthetic */ SpaceVectorConverter $$delegate_0;
    public DraggableHandler draggableHandler;
    public MutableSceneTransitionLayoutStateImpl layoutState;
    public SwipeAnimation swipeAnimation;

    public final boolean isDrivingTransition() {
        TransitionState transitionState = this.layoutState.getTransitionState();
        TransitionState.Transition transition = this.swipeAnimation.contentTransition;
        if (transition == null) {
            transition = null;
        }
        return Intrinsics.areEqual(transitionState, transition);
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final boolean isReadyToDrag() {
        if (!this.layoutState.deferTransitionProgress) {
            return true;
        }
        ElementStateScopeImpl elementStateScopeImpl = this.draggableHandler.layoutImpl.elementStateScope;
        return (elementStateScopeImpl.m833targetSizeGG5KONw(this.swipeAnimation.fromContent) == null || elementStateScopeImpl.m833targetSizeGG5KONw(this.swipeAnimation.toContent) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[PHI: r5
  0x0034: PHI (r5v6 float) = (r5v4 float), (r5v3 float) binds: [B:28:0x0040, B:20:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[PHI: r1
  0x0036: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:28:0x0040, B:20:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.compose.gesture.NestedDraggable.Controller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float onDrag(float r6) {
        /*
            r5 = this;
            com.android.compose.animation.scene.SwipeAnimation r0 = r5.swipeAnimation
            r1 = 0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 != 0) goto L8
            goto L48
        L8:
            boolean r5 = r5.isDrivingTransition()
            if (r5 == 0) goto L48
            boolean r5 = r0.isAnimatingOffset()
            if (r5 == 0) goto L15
            goto L48
        L15:
            float r5 = r0.distance()
            com.android.mechanics.MutableDragOffsetGestureContext r2 = r0.gestureContext
            float r2 = r2.getDragOffset()
            float r3 = r2 + r6
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r4 != 0) goto L26
            goto L43
        L26:
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L38
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 >= 0) goto L2f
            goto L30
        L2f:
            r1 = r3
        L30:
            int r6 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r6 <= 0) goto L36
        L34:
            r6 = r5
            goto L43
        L36:
            r6 = r1
            goto L43
        L38:
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 >= 0) goto L3d
            goto L3e
        L3d:
            r5 = r3
        L3e:
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L34
            goto L36
        L43:
            r0.setDragOffset(r6)
            float r6 = r6 - r2
            return r6
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DragControllerImpl.onDrag(float):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    @Override // com.android.compose.gesture.NestedDraggable.Controller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onDragStopped(float r11, kotlin.jvm.functions.Function1 r12, kotlin.coroutines.jvm.internal.SuspendLambda r13) {
        /*
            r10 = this;
            com.android.compose.animation.scene.SwipeAnimation r0 = r10.swipeAnimation
            boolean r1 = r10.isDrivingTransition()
            r2 = 0
            if (r1 == 0) goto Lae
            boolean r1 = r0.isAnimatingOffset()
            if (r1 == 0) goto L11
            goto Lae
        L11:
            com.android.compose.animation.scene.ContentKey r1 = r0.fromContent
            com.android.compose.animation.scene.ContentKey r3 = r0.toContent
            com.android.mechanics.MutableDragOffsetGestureContext r4 = r0.gestureContext
            float r4 = r4.getDragOffset()
            float r5 = r0.distance()
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L25
            goto La3
        L25:
            com.android.compose.animation.scene.ContentKey r7 = r0.getCurrentContent()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
            boolean r8 = r0.requiresFullDistanceSwipe
            com.android.compose.animation.scene.DraggableHandler r10 = r10.draggableHandler
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r10 = r10.layoutImpl
            if (r8 == 0) goto L3f
            if (r7 != 0) goto L3f
            float r4 = r4 / r5
            r10 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 < 0) goto La3
            goto La1
        L3f:
            androidx.compose.ui.unit.Density r8 = r10.density
            r9 = 125(0x7d, float:1.75E-43)
            float r9 = (float) r9
            float r9 = androidx.compose.ui.unit.Dp.m739constructorimpl(r9)
            float r8 = r8.mo58toPx0680j_4(r9)
            androidx.compose.ui.unit.Density r10 = r10.density
            r9 = 56
            float r9 = (float) r9
            float r9 = androidx.compose.ui.unit.Dp.m739constructorimpl(r9)
            float r10 = r10.mo58toPx0680j_4(r9)
            if (r6 >= 0) goto L7f
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto La3
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 < 0) goto L64
            goto La3
        L64:
            float r2 = -r8
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 <= 0) goto La1
            float r10 = -r10
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 > 0) goto L70
            if (r7 == 0) goto La1
        L70:
            float r10 = r4 - r5
            float r10 = java.lang.Math.abs(r10)
            float r2 = java.lang.Math.abs(r4)
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto La3
            goto La1
        L7f:
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 < 0) goto La3
            float r2 = -r8
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 > 0) goto L89
            goto La3
        L89:
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 >= 0) goto La1
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 < 0) goto L93
            if (r7 == 0) goto La1
        L93:
            float r10 = r4 - r5
            float r10 = java.lang.Math.abs(r10)
            float r2 = java.lang.Math.abs(r4)
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto La3
        La1:
            r2 = r3
            goto La4
        La3:
            r2 = r1
        La4:
            r3 = 0
            r6 = 4
            r1 = r11
            r4 = r12
            r5 = r13
            java.lang.Object r10 = com.android.compose.animation.scene.SwipeAnimation.animateOffset$default(r0, r1, r2, r3, r4, r5, r6)
            return r10
        Lae:
            java.lang.Float r10 = new java.lang.Float
            r10.<init>(r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DragControllerImpl.onDragStopped(float, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.SuspendLambda):java.lang.Object");
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toFloat-TH1AsA0$1, reason: not valid java name */
    public final float mo825toFloatTH1AsA0$1(long j) {
        return this.$$delegate_0.mo825toFloatTH1AsA0$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toFloat-k-4lQ0M$1, reason: not valid java name */
    public final float mo826toFloatk4lQ0M$1(long j) {
        return this.$$delegate_0.mo826toFloatk4lQ0M$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toIntOffset-Bjo55l4, reason: not valid java name */
    public final long mo827toIntOffsetBjo55l4(int i) {
        return this.$$delegate_0.mo827toIntOffsetBjo55l4(i);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toOffset-tuRUvjQ$1, reason: not valid java name */
    public final long mo828toOffsettuRUvjQ$1(float f) {
        return this.$$delegate_0.mo828toOffsettuRUvjQ$1(f);
    }
}
