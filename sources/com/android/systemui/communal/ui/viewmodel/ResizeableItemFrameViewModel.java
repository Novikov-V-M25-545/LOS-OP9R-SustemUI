package com.android.systemui.communal.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ResizeableItemFrameViewModel extends ExclusiveActivatable {
    public AnchoredDraggableState bottomDragState;
    public StateFlowImpl gridLayoutInfo;
    public Flow resizeInfo;
    public AnchoredDraggableState topDragState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class GridLayoutInfo {
        public int currentRow;
        public int currentSpan;
        public float heightPerSpanPx;
        public int maxHeightPx;
        public int minHeightPx;
        public int resizeMultiple;
        public int totalSpans;
        public float verticalItemSpacingPx;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GridLayoutInfo)) {
                return false;
            }
            GridLayoutInfo gridLayoutInfo = (GridLayoutInfo) obj;
            return this.currentRow == gridLayoutInfo.currentRow && this.currentSpan == gridLayoutInfo.currentSpan && this.maxHeightPx == gridLayoutInfo.maxHeightPx && this.minHeightPx == gridLayoutInfo.minHeightPx && this.resizeMultiple == gridLayoutInfo.resizeMultiple && this.totalSpans == gridLayoutInfo.totalSpans && Float.compare(this.heightPerSpanPx, gridLayoutInfo.heightPerSpanPx) == 0 && Float.compare(this.verticalItemSpacingPx, gridLayoutInfo.verticalItemSpacingPx) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.verticalItemSpacingPx) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.totalSpans, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.resizeMultiple, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.minHeightPx, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.maxHeightPx, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.currentSpan, Integer.hashCode(this.currentRow) * 31, 31), 31), 31), 31), 31), this.heightPerSpanPx, 31);
        }

        public final String toString() {
            int i = this.currentRow;
            int i2 = this.currentSpan;
            int i3 = this.maxHeightPx;
            int i4 = this.minHeightPx;
            int i5 = this.resizeMultiple;
            int i6 = this.totalSpans;
            float f = this.heightPerSpanPx;
            float f2 = this.verticalItemSpacingPx;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "GridLayoutInfo(currentRow=", ", currentSpan=", ", maxHeightPx=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", minHeightPx=", i4, ", resizeMultiple=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i5, ", totalSpans=", i6, ", heightPerSpanPx=");
            sbM.append(f);
            sbM.append(", verticalItemSpacingPx=");
            sbM.append(f2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ResizeableItemFrameViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public static final DefaultDraggableAnchors access$calculateAnchorsForHandle(ResizeableItemFrameViewModel resizeableItemFrameViewModel, DragHandle dragHandle, GridLayoutInfo gridLayoutInfo) {
        int i;
        resizeableItemFrameViewModel.getClass();
        int i2 = 0;
        if (gridLayoutInfo != null) {
            int i3 = gridLayoutInfo.maxHeightPx;
            int i4 = gridLayoutInfo.minHeightPx;
            int i5 = gridLayoutInfo.currentSpan;
            int i6 = gridLayoutInfo.resizeMultiple;
            float f = gridLayoutInfo.heightPerSpanPx;
            float f2 = gridLayoutInfo.verticalItemSpacingPx;
            int i7 = gridLayoutInfo.totalSpans;
            int iFloor = ((int) Math.floor(((double) RangesKt.coerceIn((int) Math.ceil((i4 + f2) / (f + f2)), i6, i7)) / ((double) i6))) * i6;
            if (iFloor > i5) {
                iFloor = i5;
            }
            int iFloor2 = ((int) Math.floor(((double) RangesKt.coerceIn((int) Math.ceil((i3 + f2) / (f + f2)), i6, i7)) / ((double) i6))) * i6;
            if (iFloor2 < i5) {
                iFloor2 = i5;
            }
            int i8 = gridLayoutInfo.currentRow;
            boolean z = i5 == iFloor;
            DragHandle dragHandle2 = DragHandle.TOP;
            if ((dragHandle != dragHandle2 || i8 != 0 || !z) && ((dragHandle != DragHandle.BOTTOM || i8 + i5 != iFloor2 || !z) && (dragHandle != dragHandle2 || i5 != iFloor2))) {
                int iFloor3 = ((int) Math.floor(((double) RangesKt.coerceIn((int) Math.ceil((i4 + f2) / (f + f2)), i6, i7)) / ((double) i6))) * i6;
                if (iFloor3 > i5) {
                    iFloor3 = i5;
                }
                int iFloor4 = ((int) Math.floor(((double) RangesKt.coerceIn((int) Math.ceil((i3 + f2) / (f + f2)), i6, i7)) / ((double) i6))) * i6;
                if (iFloor4 < i5) {
                    iFloor4 = i5;
                }
                if (dragHandle == dragHandle2) {
                    i = (i8 + i5) - iFloor3;
                    if (i < 0) {
                        i = 0;
                    }
                } else {
                    i = i8 + iFloor4;
                    if (i > i7) {
                        i = i7;
                    }
                }
                if (dragHandle == dragHandle2) {
                    int i9 = (i8 + i5) - iFloor4;
                    if (i9 >= 0) {
                        i2 = i9;
                    }
                } else {
                    int i10 = iFloor3 + i8;
                    if (i10 <= i7) {
                        i7 = i10;
                    }
                    i2 = i7;
                }
                if (dragHandle != dragHandle2) {
                    i8 += i5;
                }
                ResizeableItemFrameViewModel$$ExternalSyntheticLambda1 resizeableItemFrameViewModel$$ExternalSyntheticLambda1 = new ResizeableItemFrameViewModel$$ExternalSyntheticLambda1();
                resizeableItemFrameViewModel$$ExternalSyntheticLambda1.f$0 = gridLayoutInfo;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda1.f$1 = i2;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda1.f$2 = i;
                resizeableItemFrameViewModel$$ExternalSyntheticLambda1.f$3 = i8;
                VarHandle.storeStoreFence();
                return AnchoredDraggableKt.DraggableAnchors(resizeableItemFrameViewModel$$ExternalSyntheticLambda1);
            }
        }
        return AnchoredDraggableKt.DraggableAnchors(new ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(0));
    }

    public static Integer getNextAnchor(AnchoredDraggableState anchoredDraggableState, boolean z) {
        int iIntValue;
        int iIntValue2 = ((Number) anchoredDraggableState.currentValue$delegate.getValue()).intValue();
        int i = anchoredDraggableState.getAnchors().size;
        Integer num = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < i; i3++) {
            Integer num2 = (Integer) CollectionsKt.getOrNull(i3, anchoredDraggableState.getAnchors().keys);
            if (num2 != null && (iIntValue = num2.intValue()) != iIntValue2) {
                int i4 = z ? iIntValue2 - iIntValue : iIntValue - iIntValue2;
                if (1 <= i4 && i4 < i2) {
                    num = num2;
                    i2 = i4;
                }
            }
        }
        return num;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1 r0 = (com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1 r0 = new com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$$inlined$coroutineScopeTraced$1 r6 = new com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel$onActivated$$inlined$coroutineScopeTraced$1
            r2 = 0
            java.lang.String r4 = "ResizeableItemFrameViewModel.onActivated"
            r6.<init>(r2, r4, r5)
            r0.L$0 = r2
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L50
            return r1
        L50:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
