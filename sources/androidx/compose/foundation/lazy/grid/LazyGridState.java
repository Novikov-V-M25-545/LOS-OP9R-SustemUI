package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridState implements ScrollableState {
    public static final SaverKt.AnonymousClass1 Saver = ListSaverKt.listSaver(new LazyGridState$$ExternalSyntheticLambda2(), new LazyGridState$$ExternalSyntheticLambda3());
    public final LazyLayoutScrollDeltaBetweenPasses _lazyLayoutScrollDeltaBetweenPasses;
    public LazyGridMeasureResult approachLayoutInfo;
    public final AwaitFirstLayoutModifier awaitLayoutModifier;
    public final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    public final ParcelableSnapshotMutableState canScrollBackward$delegate;
    public final ParcelableSnapshotMutableState canScrollForward$delegate;
    public boolean hasLookaheadOccurred;
    public final MutableInteractionSourceImpl internalInteractionSource;
    public final LazyLayoutItemAnimator itemAnimator;
    public final ParcelableSnapshotMutableState layoutInfoState;
    public final MutableState measurementScopeInvalidator;
    public final LazyLayoutPinnedItemList pinnedItems;
    public final MutableState placementScopeInvalidator;
    public final LazyGridState$prefetchScope$1 prefetchScope;
    public final LazyLayoutPrefetchState prefetchState;
    public final DefaultLazyGridPrefetchStrategy prefetchStrategy;
    public final boolean prefetchingEnabled;
    public LayoutNode remeasurement;
    public final LazyGridState$remeasurementModifier$1 remeasurementModifier;
    public final LazyGridScrollPosition scrollPosition;
    public float scrollToBeConsumed;
    public final DefaultScrollableState scrollableState;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return LazyGridState.this.scroll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $index;
        final /* synthetic */ int $scrollOffset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$index = i;
            this.$scrollOffset = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LazyGridState.this.new AnonymousClass2(this.$index, this.$scrollOffset, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((ScrollScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LazyGridState.this.snapToItemIndexInternal$foundation(this.$index, this.$scrollOffset);
            return Unit.INSTANCE;
        }
    }

    public LazyGridState(int i, int i2) {
        DefaultLazyGridPrefetchStrategy defaultLazyGridPrefetchStrategy = new DefaultLazyGridPrefetchStrategy();
        defaultLazyGridPrefetchStrategy.lineToPrefetch = -1;
        defaultLazyGridPrefetchStrategy.currentLinePrefetchHandles = new MutableVector(0, new LazyLayoutPrefetchState.PrefetchHandle[16]);
        defaultLazyGridPrefetchStrategy.previousPassItemCount = -1;
        VarHandle.storeStoreFence();
        this.prefetchStrategy = defaultLazyGridPrefetchStrategy;
        LazyGridScrollPosition lazyGridScrollPosition = new LazyGridScrollPosition();
        lazyGridScrollPosition.index$delegate = new ParcelableSnapshotMutableIntState(i);
        lazyGridScrollPosition.scrollOffset$delegate = new ParcelableSnapshotMutableIntState(i2);
        lazyGridScrollPosition.nearestRangeState = new LazyLayoutNearestRangeState(i, 90, 200);
        VarHandle.storeStoreFence();
        this.scrollPosition = lazyGridScrollPosition;
        this.layoutInfoState = new ParcelableSnapshotMutableState(LazyGridStateKt.EmptyLazyGridLayoutInfo, NeverEqualPolicy.INSTANCE);
        this.internalInteractionSource = InteractionSourceKt.MutableInteractionSource();
        LazyGridState$$ExternalSyntheticLambda0 lazyGridState$$ExternalSyntheticLambda0 = new LazyGridState$$ExternalSyntheticLambda0();
        lazyGridState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollableState = ScrollableStateKt.ScrollableState(lazyGridState$$ExternalSyntheticLambda0);
        this.prefetchingEnabled = true;
        LazyGridState$remeasurementModifier$1 lazyGridState$remeasurementModifier$1 = new LazyGridState$remeasurementModifier$1();
        lazyGridState$remeasurementModifier$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.remeasurementModifier = lazyGridState$remeasurementModifier$1;
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.itemAnimator = new LazyLayoutItemAnimator();
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        LazyGridState$$ExternalSyntheticLambda1 lazyGridState$$ExternalSyntheticLambda1 = new LazyGridState$$ExternalSyntheticLambda1();
        lazyGridState$$ExternalSyntheticLambda1.f$0 = this;
        lazyGridState$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        this.prefetchState = new LazyLayoutPrefetchState(lazyGridState$$ExternalSyntheticLambda1);
        LazyGridState$prefetchScope$1 lazyGridState$prefetchScope$1 = new LazyGridState$prefetchScope$1();
        lazyGridState$prefetchScope$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.prefetchScope = lazyGridState$prefetchScope$1;
        this.pinnedItems = new LazyLayoutPinnedItemList();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m168constructorimpl$default();
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m168constructorimpl$default();
        Boolean bool = Boolean.FALSE;
        this.canScrollForward$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.canScrollBackward$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this._lazyLayoutScrollDeltaBetweenPasses = new LazyLayoutScrollDeltaBetweenPasses();
    }

    public static Object animateScrollToItem$default(LazyGridState lazyGridState, int i, Continuation continuation) {
        lazyGridState.getClass();
        Object objScroll = lazyGridState.scroll(MutatePriority.Default, new LazyGridState$animateScrollToItem$2(lazyGridState, i, 0, null), continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyMeasureResult$foundation(androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.applyMeasureResult$foundation(androidx.compose.foundation.lazy.grid.LazyGridMeasureResult, boolean, boolean):void");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    public final LazyGridMeasureResult getLayoutInfo() {
        return (LazyGridMeasureResult) this.layoutInfoState.getValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final void notifyPrefetchOnScroll(float f, LazyGridMeasureResult lazyGridMeasureResult) {
        if (this.prefetchingEnabled) {
            DefaultLazyGridPrefetchStrategy defaultLazyGridPrefetchStrategy = this.prefetchStrategy;
            MutableVector mutableVector = defaultLazyGridPrefetchStrategy.currentLinePrefetchHandles;
            List list = lazyGridMeasureResult.visibleItemsInfo;
            Orientation orientation = lazyGridMeasureResult.orientation;
            if (!list.isEmpty()) {
                int i = 0;
                boolean z = f < 0.0f;
                int iCalculateLineIndexToPrefetch = DefaultLazyGridPrefetchStrategy.calculateLineIndexToPrefetch(lazyGridMeasureResult, z);
                int iCalculateClosestNextItemToPrefetch = DefaultLazyGridPrefetchStrategy.calculateClosestNextItemToPrefetch(lazyGridMeasureResult, z);
                if (iCalculateClosestNextItemToPrefetch >= 0 && iCalculateClosestNextItemToPrefetch < lazyGridMeasureResult.totalItemsCount) {
                    if (iCalculateLineIndexToPrefetch != defaultLazyGridPrefetchStrategy.lineToPrefetch && iCalculateLineIndexToPrefetch >= 0) {
                        if (defaultLazyGridPrefetchStrategy.wasScrollingForward != z) {
                            Object[] objArr = mutableVector.content;
                            int i2 = mutableVector.size;
                            for (int i3 = 0; i3 < i2; i3++) {
                                ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i3]).cancel();
                            }
                        }
                        defaultLazyGridPrefetchStrategy.wasScrollingForward = z;
                        defaultLazyGridPrefetchStrategy.lineToPrefetch = iCalculateLineIndexToPrefetch;
                        mutableVector.clear();
                        mutableVector.addAll(mutableVector.size, this.prefetchScope.scheduleLinePrefetch(iCalculateLineIndexToPrefetch));
                    }
                    if (z) {
                        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.last(lazyGridMeasureResult.visibleItemsInfo);
                        if (((LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(lazyGridItemInfo, orientation) + LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(lazyGridItemInfo, orientation)) + lazyGridMeasureResult.mainAxisItemSpacing) - lazyGridMeasureResult.viewportEndOffset < (-f)) {
                            Object[] objArr2 = mutableVector.content;
                            int i4 = mutableVector.size;
                            while (i < i4) {
                                ((LazyLayoutPrefetchState.PrefetchHandle) objArr2[i]).markAsUrgent();
                                i++;
                            }
                        }
                    } else if (lazyGridMeasureResult.viewportStartOffset - LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis((LazyGridItemInfo) CollectionsKt.first(lazyGridMeasureResult.visibleItemsInfo), orientation) < f) {
                        Object[] objArr3 = mutableVector.content;
                        int i5 = mutableVector.size;
                        while (i < i5) {
                            ((LazyLayoutPrefetchState.PrefetchHandle) objArr3[i]).markAsUrgent();
                            i++;
                        }
                    }
                }
            }
            defaultLazyGridPrefetchStrategy.previousPassDelta = f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r5.scrollableState.scroll(r6, r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object scroll(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L51
            goto L60
        L51:
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            androidx.compose.foundation.gestures.DefaultScrollableState r5 = r5.scrollableState
            java.lang.Object r5 = r5.scroll(r6, r7, r0)
            if (r5 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.scroll(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object scrollToItem(int i, int i2, Continuation continuation) {
        Object objScroll = scroll(MutatePriority.Default, new AnonymousClass2(i, i2, null), continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }

    public final void snapToItemIndexInternal$foundation(int i, int i2) {
        LazyGridScrollPosition lazyGridScrollPosition = this.scrollPosition;
        if (lazyGridScrollPosition.index$delegate.getIntValue() != i || lazyGridScrollPosition.scrollOffset$delegate.getIntValue() != i2) {
            LazyLayoutItemAnimator lazyLayoutItemAnimator = this.itemAnimator;
            lazyLayoutItemAnimator.releaseAnimations();
            lazyLayoutItemAnimator.keyIndexMap = null;
            lazyLayoutItemAnimator.firstVisibleIndex = -1;
        }
        lazyGridScrollPosition.update(i, i2);
        lazyGridScrollPosition.lastKnownFirstItemKey = null;
        LayoutNode layoutNode = this.remeasurement;
        if (layoutNode != null) {
            layoutNode.forceRemeasure();
        }
    }
}
