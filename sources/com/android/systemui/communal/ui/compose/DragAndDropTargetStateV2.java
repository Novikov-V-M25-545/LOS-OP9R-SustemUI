package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasureResult;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridScrollPosition;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRectKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropTargetStateV2 {
    public float autoScrollThreshold;
    public int columnWidth;
    public ContentListState contentListState;
    public long contentOffset;
    public long dragOffset;
    public CommunalContentModel.WidgetPlaceholder placeHolder;
    public Integer placeHolderIndex;
    public Object previousTargetItemKey;
    public CoroutineScope scope;
    public BufferedChannel scrollChannel;
    public LazyGridState state;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$performDragAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Integer $scrollToIndex;
        final /* synthetic */ LazyGridItemInfo $targetItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Integer num, LazyGridItemInfo lazyGridItemInfo, Continuation continuation) {
            super(2, continuation);
            this.$scrollToIndex = num;
            this.$targetItem = lazyGridItemInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DragAndDropTargetStateV2.this.new AnonymousClass1(this.$scrollToIndex, this.$targetItem, continuation);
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
                LazyGridState lazyGridState = DragAndDropTargetStateV2.this.state;
                int iIntValue = this.$scrollToIndex.intValue();
                int intValue = DragAndDropTargetStateV2.this.state.scrollPosition.scrollOffset$delegate.getIntValue();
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
            DragAndDropTargetStateV2.this.movePlaceholderTo$1(((LazyGridMeasuredItem) this.$targetItem).key);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06271 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06271(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            DragAndDropTargetStateV2.this.processScrollRequests(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$2, reason: invalid class name */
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
            return DragAndDropTargetStateV2.this.new AnonymousClass2(this.$amount, continuation);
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
                LazyGridState lazyGridState = DragAndDropTargetStateV2.this.state;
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
            DragAndDropTargetStateV2.this.performDragAction();
            return Unit.INSTANCE;
        }
    }

    public final void movePlaceholderTo$1(Object obj) {
        int iIndexOf;
        ContentListState contentListState = this.contentListState;
        SnapshotStateList snapshotStateList = contentListState.list;
        SnapshotStateList snapshotStateList2 = contentListState.list;
        CommunalContentModel.WidgetPlaceholder widgetPlaceholder = this.placeHolder;
        if (snapshotStateList.contains(widgetPlaceholder)) {
            ListIterator listIterator = snapshotStateList2.listIterator();
            int i = 0;
            while (true) {
                StateListIterator stateListIterator = (StateListIterator) listIterator;
                if (!stateListIterator.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(((CommunalContentModel) stateListIterator.next()).getKey(), obj)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || (iIndexOf = snapshotStateList2.indexOf(widgetPlaceholder)) == i) {
                return;
            }
            contentListState.swapItems(iIndexOf, i);
        }
    }

    public final void performDragAction() {
        Object next;
        Integer numValueOf;
        LazyGridState lazyGridState = this.state;
        LazyGridMeasureResult layoutInfo = lazyGridState.getLayoutInfo();
        LazyGridScrollPosition lazyGridScrollPosition = lazyGridState.scrollPosition;
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(layoutInfo.visibleItemsInfo);
        DragAndDropTargetStateV2$$ExternalSyntheticLambda0 dragAndDropTargetStateV2$$ExternalSyntheticLambda0 = new DragAndDropTargetStateV2$$ExternalSyntheticLambda0();
        dragAndDropTargetStateV2$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FilteringSequence filteringSequenceFilter = SequencesKt.filter(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, dragAndDropTargetStateV2$$ExternalSyntheticLambda0);
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(this.dragOffset, this.contentOffset);
        Iterator it = filteringSequenceFilter.iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                next = null;
                break;
            }
            next = anonymousClass1.next();
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) next);
            if (IntRectKt.toRect(IntRectKt.m759IntRectVbeCjmY(lazyGridMeasuredItem.offset, lazyGridMeasuredItem.size)).m388containsk4lQ0M(jM383minusMKHz9U)) {
                break;
            }
        }
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) next;
        if (lazyGridItemInfo != null) {
            LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) lazyGridItemInfo;
            Object obj = lazyGridMeasuredItem2.key;
            if (!obj.equals(this.previousTargetItemKey)) {
                this.previousTargetItemKey = obj;
                int i = lazyGridMeasuredItem2.index;
                if (i == lazyGridScrollPosition.index$delegate.getIntValue()) {
                    numValueOf = this.placeHolderIndex;
                } else {
                    Integer num = this.placeHolderIndex;
                    numValueOf = (num != null && num.intValue() == lazyGridScrollPosition.index$delegate.getIntValue()) ? Integer.valueOf(i) : null;
                }
                if (numValueOf != null) {
                    BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(numValueOf, lazyGridItemInfo, null), 3);
                } else {
                    movePlaceholderTo$1(obj);
                }
                this.placeHolderIndex = Integer.valueOf(i);
                return;
            }
        }
        if (lazyGridItemInfo == null) {
            this.previousTargetItemKey = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0043 -> B:18:0x0046). Please report as a decompilation issue!!! */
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
    public final java.lang.Object processScrollRequests(kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2.C06271
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$1 r0 = (com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2.C06271) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$1 r0 = new com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r7 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r7
            r0.<init>(r7)
        L1a:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
        L39:
            kotlinx.coroutines.channels.BufferedChannel r7 = r6.scrollChannel
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.receive(r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r6.state
            androidx.compose.foundation.gestures.DefaultScrollableState r2 = r2.scrollableState
            boolean r2 = r2.isScrollInProgress()
            if (r2 == 0) goto L57
            goto L39
        L57:
            r2 = 0
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto L60
            r6.performDragAction()
            goto L39
        L60:
            kotlinx.coroutines.CoroutineScope r2 = r6.scope
            com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$2 r5 = new com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2$processScrollRequests$2
            r5.<init>(r7, r3)
            r7 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r3, r5, r7)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.DragAndDropTargetStateV2.processScrollRequests(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
