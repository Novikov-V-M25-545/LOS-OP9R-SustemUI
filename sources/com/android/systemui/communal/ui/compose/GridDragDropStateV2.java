package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridDragDropStateV2 {
    public float autoScrollThreshold;
    public int columnWidth;
    public ContentListState contentListState;
    public long contentOffset;
    public ParcelableSnapshotMutableState currentDragPositionOnScreen$delegate;
    public ParcelableSnapshotMutableState draggingItemDraggedDelta$delegate;
    public ParcelableSnapshotMutableState draggingItemInitialOffset$delegate;
    public ParcelableSnapshotMutableState draggingItemKey$delegate;
    public ParcelableSnapshotMutableState draggingItemWhileScrolling$delegate;
    public ParcelableSnapshotMutableState isDraggingToRemove$delegate;
    public Object previousTargetItemKey;
    public CoroutineScope scope;
    public BufferedChannel scrollChannel;
    public CommunalContentModel.Spacer spacer;
    public LazyGridState state;
    public Function1 updateDragPositionForRemove;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.GridDragDropStateV2$performDragAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LazyGridItemInfo $draggingItem;
        final /* synthetic */ Integer $scrollToIndex;
        final /* synthetic */ LazyGridItemInfo $targetItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Integer num, LazyGridItemInfo lazyGridItemInfo, LazyGridItemInfo lazyGridItemInfo2, Continuation continuation) {
            super(2, continuation);
            this.$scrollToIndex = num;
            this.$draggingItem = lazyGridItemInfo;
            this.$targetItem = lazyGridItemInfo2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GridDragDropStateV2.this.new AnonymousClass1(this.$scrollToIndex, this.$draggingItem, this.$targetItem, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyGridState lazyGridState = GridDragDropStateV2.this.state;
                int iIntValue = this.$scrollToIndex.intValue();
                int intValue = GridDragDropStateV2.this.state.scrollPosition.scrollOffset$delegate.getIntValue();
                this.label = 1;
                if (lazyGridState.scrollToItem(iIntValue, intValue, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GridDragDropStateV2.this.contentListState.swapItems(((LazyGridMeasuredItem) this.$draggingItem).index, ((LazyGridMeasuredItem) this.$targetItem).index);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06281(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            GridDragDropStateV2.this.processScrollRequests(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $amount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, Continuation continuation) {
            super(2, continuation);
            this.$amount = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GridDragDropStateV2.this.new AnonymousClass2(this.$amount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LazyGridState lazyGridState = GridDragDropStateV2.this.state;
                float f = this.$amount;
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(1000, 250, null, 4);
                this.label = 1;
                if (ScrollExtensionsKt.animateScrollBy(lazyGridState, f, tweenSpecTween$default, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GridDragDropStateV2.this.performDragAction();
            return Unit.INSTANCE;
        }
    }

    public final String getDraggingItemKey() {
        return (String) this.draggingItemKey$delegate.getValue();
    }

    public final LazyGridItemInfo getDraggingItemLayoutInfo() {
        Object next;
        Iterator it = this.state.getLayoutInfo().visibleItemsInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((LazyGridMeasuredItem) ((LazyGridItemInfo) next)).key, getDraggingItemKey())) {
                break;
            }
        }
        return (LazyGridItemInfo) next;
    }

    /* JADX INFO: renamed from: getDraggingItemOffset-F1C5BW0, reason: not valid java name */
    public final long m955getDraggingItemOffsetF1C5BW0() {
        LazyGridItemInfo draggingItemLayoutInfo = getDraggingItemLayoutInfo();
        if (draggingItemLayoutInfo == null) {
            return 0L;
        }
        long jM384plusMKHz9U = Offset.m384plusMKHz9U(((Offset) this.draggingItemInitialOffset$delegate.getValue()).packedValue, ((Offset) this.draggingItemDraggedDelta$delegate.getValue()).packedValue);
        long j = ((LazyGridMeasuredItem) draggingItemLayoutInfo).offset;
        return Offset.m383minusMKHz9U(jM384plusMKHz9U, (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void performDragAction() {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.GridDragDropStateV2.performDragAction():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object processScrollRequests(kotlinx.coroutines.CoroutineScope r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.communal.ui.compose.GridDragDropStateV2.C06281
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$1 r0 = (com.android.systemui.communal.ui.compose.GridDragDropStateV2.C06281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$1 r0 = new com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r7 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r7
            r0.<init>(r7)
        L1a:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
        L38:
            kotlinx.coroutines.channels.BufferedChannel r7 = r5.scrollChannel
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.receive(r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r5.state
            androidx.compose.foundation.gestures.DefaultScrollableState r2 = r2.scrollableState
            boolean r2 = r2.isScrollInProgress()
            if (r2 == 0) goto L56
            goto L38
        L56:
            r2 = 0
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto L5f
            r5.performDragAction()
            goto L38
        L5f:
            com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$2 r2 = new com.android.systemui.communal.ui.compose.GridDragDropStateV2$processScrollRequests$2
            r4 = 0
            r2.<init>(r7, r4)
            r7 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r6, r4, r4, r2, r7)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.GridDragDropStateV2.processScrollRequests(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
