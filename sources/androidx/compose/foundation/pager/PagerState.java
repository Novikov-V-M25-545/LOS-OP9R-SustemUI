package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PagerState implements ScrollableState {
    public float accumulator;
    public PagerMeasureResult approachLayoutInfo;
    public AwaitFirstLayoutModifier awaitLayoutModifier;
    public LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    public ParcelableSnapshotMutableState canScrollBackward$delegate;
    public ParcelableSnapshotMutableState canScrollForward$delegate;
    public LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    public Density density;
    public int firstVisiblePage;
    public int firstVisiblePageOffset;
    public boolean hasLookaheadOccurred;
    public int indexToPrefetch;
    public MutableInteractionSourceImpl internalInteractionSource;
    public ParcelableSnapshotMutableState isLastScrollBackwardState;
    public ParcelableSnapshotMutableState isLastScrollForwardState;
    public long maxScrollOffset;
    public MutableState measurementScopeInvalidator;
    public long minScrollOffset;
    public ParcelableSnapshotMutableState pagerLayoutInfoState;
    public LazyLayoutPinnedItemList pinnedPages;
    public MutableState placementScopeInvalidator;
    public LazyLayoutPrefetchState prefetchState;
    public boolean prefetchingEnabled;
    public long premeasureConstraints;
    public float previousPassDelta;
    public ParcelableSnapshotMutableIntState programmaticScrollTargetPage$delegate;
    public ParcelableSnapshotMutableState remeasurement$delegate;
    public PagerState$remeasurementModifier$1 remeasurementModifier;
    public PagerScrollPosition scrollPosition;
    public DefaultScrollableState scrollableState;
    public DerivedSnapshotState settledPage$delegate;
    public ParcelableSnapshotMutableIntState settledPageState$delegate;
    public ParcelableSnapshotMutableState upDownDifference$delegate;
    public boolean wasPrefetchingForward;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerState$animateScrollToPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        int I$0;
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
            return PagerState.this.animateScrollToPage(0, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerState$animateScrollToPage$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ AnimationSpec $animationSpec;
        final /* synthetic */ int $targetPage;
        final /* synthetic */ float $targetPageOffsetToSnappedPosition;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, float f, AnimationSpec animationSpec, Continuation continuation) {
            super(2, continuation);
            this.$targetPage = i;
            this.$targetPageOffsetToSnappedPosition = f;
            this.$animationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = PagerState.this.new AnonymousClass3(this.$targetPage, this.$targetPageOffsetToSnappedPosition, this.$animationSpec, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[PHI: r1
  0x0079: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:27:0x007e, B:24:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                kotlin.ResultKt.throwOnFailure(r12)
                return r2
            Lf:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L17:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                androidx.compose.foundation.gestures.ScrollScope r12 = (androidx.compose.foundation.gestures.ScrollScope) r12
                androidx.compose.foundation.pager.PagerState r1 = androidx.compose.foundation.pager.PagerState.this
                androidx.compose.foundation.pager.PagerScrollScopeKt$LazyLayoutScrollScope$1 r4 = new androidx.compose.foundation.pager.PagerScrollScopeKt$LazyLayoutScrollScope$1
                r4.<init>()
                r4.$state = r1
                r4.$$delegate_0 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                int r12 = r11.$targetPage
                float r5 = r11.$targetPageOffsetToSnappedPosition
                androidx.compose.animation.core.AnimationSpec r6 = r11.$animationSpec
                r11.label = r3
                float r7 = androidx.compose.foundation.pager.PagerStateKt.DefaultPositionThreshold
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r12)
                int r7 = r7.intValue()
                int r7 = r1.coerceInPageRange(r7)
                androidx.compose.runtime.ParcelableSnapshotMutableIntState r8 = r1.programmaticScrollTargetPage$delegate
                r8.setIntValue(r7)
                int r7 = r1.firstVisiblePage
                r8 = 0
                if (r12 <= r7) goto L4f
                r7 = r3
                goto L50
            L4f:
                r7 = r8
            L50:
                int r9 = r4.getLastVisibleItemIndex()
                int r10 = r1.firstVisiblePage
                int r9 = r9 - r10
                int r9 = r9 + r3
                if (r7 == 0) goto L60
                int r3 = r4.getLastVisibleItemIndex()
                if (r12 > r3) goto L66
            L60:
                if (r7 != 0) goto L85
                int r3 = r1.firstVisiblePage
                if (r12 >= r3) goto L85
            L66:
                int r3 = r1.firstVisiblePage
                int r3 = r12 - r3
                int r3 = java.lang.Math.abs(r3)
                r10 = 3
                if (r3 < r10) goto L85
                if (r7 == 0) goto L7b
                int r3 = r12 - r9
                int r1 = r1.firstVisiblePage
                if (r3 >= r1) goto L82
            L79:
                r3 = r1
                goto L82
            L7b:
                int r9 = r9 + r12
                int r1 = r1.firstVisiblePage
                if (r9 <= r1) goto L81
                goto L79
            L81:
                r3 = r9
            L82:
                r4.snapToItem(r3, r8)
            L85:
                int r12 = r4.calculateDistanceTo(r12)
                float r12 = (float) r12
                float r12 = r12 + r5
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda1 r3 = new androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda1
                r3.<init>()
                r3.f$0 = r1
                r3.f$1 = r4
                java.lang.invoke.VarHandle.storeStoreFence()
                r1 = 4
                java.lang.Object r11 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r12, r6, r3, r11, r1)
                if (r11 != r0) goto La4
                goto La5
            La4:
                r11 = r2
            La5:
                if (r11 != r0) goto La8
                return r0
            La8:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerState$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05371(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PagerState.scroll$suspendImpl(PagerState.this, null, null, this);
        }
    }

    public static int calculatePrefetchIndex(boolean z, PagerMeasureResult pagerMeasureResult) {
        int i = pagerMeasureResult.beyondViewportPageCount;
        if (!z) {
            return (((MeasuredPage) CollectionsKt.first(pagerMeasureResult.visiblePagesInfo)).index - i) - 1;
        }
        int i2 = i + 1;
        if (i2 < 0) {
            return Integer.MAX_VALUE;
        }
        return ((MeasuredPage) CollectionsKt.last(pagerMeasureResult.visiblePagesInfo)).index + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (r9.scroll(r7, r8, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object scroll$suspendImpl(androidx.compose.foundation.pager.PagerState r6, androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.pager.PagerState.C05371
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = (androidx.compose.foundation.pager.PagerState.C05371) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = new androidx.compose.foundation.pager.PagerState$scroll$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.PagerState r6 = (androidx.compose.foundation.pager.PagerState) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L85
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            androidx.compose.foundation.MutatePriority r7 = (androidx.compose.foundation.MutatePriority) r7
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.PagerState r6 = (androidx.compose.foundation.pager.PagerState) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r5
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r9 = r6.awaitLayoutModifier
            java.lang.Object r9 = r9.waitForFirstLayout(r0)
            if (r9 != r1) goto L5e
            goto L5f
        L5e:
            r9 = r3
        L5f:
            if (r9 != r1) goto L62
            goto L84
        L62:
            androidx.compose.foundation.gestures.DefaultScrollableState r9 = r6.scrollableState
            boolean r9 = r9.isScrollInProgress()
            if (r9 != 0) goto L73
            int r9 = r6.getCurrentPage()
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r2 = r6.settledPageState$delegate
            r2.setIntValue(r9)
        L73:
            androidx.compose.foundation.gestures.DefaultScrollableState r9 = r6.scrollableState
            r0.L$0 = r6
            r2 = 0
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r7 = r9.scroll(r7, r8, r0)
            if (r7 != r1) goto L85
        L84:
            return r1
        L85:
            r7 = -1
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r6 = r6.programmaticScrollTargetPage$delegate
            r6.setIntValue(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.scroll$suspendImpl(androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object scrollToPage$default(PagerState pagerState, int i, Continuation continuation) {
        pagerState.getClass();
        Object objScroll = pagerState.scroll(MutatePriority.Default, new PagerState$scrollToPage$2(pagerState, 0.0f, i, null), continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object animateScrollToPage(int r12, androidx.compose.animation.core.SpringSpec r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.pager.PagerState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = (androidx.compose.foundation.pager.PagerState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r14)
            return r3
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            float r12 = r0.F$0
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            kotlin.ResultKt.throwOnFailure(r14)
            r9 = r2
            goto L73
        L41:
            kotlin.ResultKt.throwOnFailure(r14)
            int r14 = r11.getCurrentPage()
            r2 = 0
            if (r12 != r14) goto L54
            float r14 = r11.getCurrentPageOffsetFraction()
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 != 0) goto L54
            goto Lb8
        L54:
            int r14 = r11.getPageCount()
            if (r14 != 0) goto L5b
            goto Lb8
        L5b:
            r0.L$0 = r13
            r0.I$0 = r12
            r0.F$0 = r2
            r0.label = r5
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r14 = r11.awaitLayoutModifier
            java.lang.Object r14 = r14.waitForFirstLayout(r0)
            if (r14 != r1) goto L6c
            goto L6d
        L6c:
            r14 = r3
        L6d:
            if (r14 != r1) goto L70
            goto Lb7
        L70:
            r9 = r13
            r13 = r12
            r12 = r2
        L73:
            double r5 = (double) r12
            r7 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r14 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r14 > 0) goto L81
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r14 > 0) goto L81
            goto L98
        L81:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "pageOffsetFraction "
            r14.<init>(r2)
            r14.append(r12)
            java.lang.String r2 = " is not within the range -0.5 to 0.5"
            r14.append(r2)
            java.lang.String r14 = r14.toString()
            androidx.compose.foundation.internal.InlineClassHelperKt.throwIllegalArgumentException(r14)
        L98:
            int r7 = r11.coerceInPageRange(r13)
            int r13 = r11.getPageSizeWithSpacing$foundation()
            float r13 = (float) r13
            float r8 = r12 * r13
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$3 r5 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$3
            r10 = 0
            r6 = r11
            r5.<init>(r7, r8, r9, r10)
            r11 = 0
            r0.L$0 = r11
            r0.label = r4
            androidx.compose.foundation.MutatePriority r11 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r11 = r6.scroll(r11, r5, r0)
            if (r11 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.animateScrollToPage(int, androidx.compose.animation.core.SpringSpec, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x011a A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:53:0x00b9, B:57:0x00c8, B:60:0x00d1, B:63:0x00de, B:65:0x00ea, B:77:0x0125, B:71:0x011a, B:68:0x0102), top: B:89:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125 A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #0 {all -> 0x0160, blocks: (B:53:0x00b9, B:57:0x00c8, B:60:0x00d1, B:63:0x00de, B:65:0x00ea, B:77:0x0125, B:71:0x011a, B:68:0x0102), top: B:89:0x00b9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyMeasureResult$foundation(androidx.compose.foundation.pager.PagerMeasureResult r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.applyMeasureResult$foundation(androidx.compose.foundation.pager.PagerMeasureResult, boolean, boolean):void");
    }

    public final int coerceInPageRange(int i) {
        if (getPageCount() > 0) {
            return RangesKt.coerceIn(i, 0, getPageCount() - 1);
        }
        return 0;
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

    public final int getCurrentPage() {
        return this.scrollPosition.currentPage$delegate.getIntValue();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.scrollPosition.currentPageOffsetFraction$delegate.getFloatValue();
    }

    public final PagerMeasureResult getLayoutInfo() {
        return (PagerMeasureResult) this.pagerLayoutInfoState.getValue();
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).pageSize;
    }

    public final int getPageSizeWithSpacing$foundation() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).pageSpacing + getPageSize$foundation();
    }

    /* JADX INFO: renamed from: getUpDownDifference-F1C5BW0$foundation, reason: not valid java name */
    public final long m176getUpDownDifferenceF1C5BW0$foundation() {
        return ((Offset) this.upDownDifference$delegate.getValue()).packedValue;
    }

    public final boolean isNotGestureAction$foundation() {
        return ((int) Float.intBitsToFloat((int) (m176getUpDownDifferenceF1C5BW0$foundation() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (m176getUpDownDifferenceF1C5BW0$foundation() & 4294967295L))) == 0;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final void notifyPrefetch(float f, PagerMeasureResult pagerMeasureResult) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3;
        if (this.prefetchingEnabled && !pagerMeasureResult.visiblePagesInfo.isEmpty()) {
            boolean z = f > 0.0f;
            int iCalculatePrefetchIndex = calculatePrefetchIndex(z, pagerMeasureResult);
            if (iCalculatePrefetchIndex < 0 || iCalculatePrefetchIndex >= getPageCount()) {
                return;
            }
            if (iCalculatePrefetchIndex != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z && (prefetchHandle3 = this.currentPrefetchHandle) != null) {
                    prefetchHandle3.cancel();
                }
                this.wasPrefetchingForward = z;
                this.indexToPrefetch = iCalculatePrefetchIndex;
                this.currentPrefetchHandle = this.prefetchState.m167schedulePrecompositionAndPremeasure_EkL_Y$foundation(iCalculatePrefetchIndex, this.premeasureConstraints, true, null);
            }
            if (z) {
                if ((((MeasuredPage) CollectionsKt.last(pagerMeasureResult.visiblePagesInfo)).offset + (pagerMeasureResult.pageSize + pagerMeasureResult.pageSpacing)) - pagerMeasureResult.viewportEndOffset >= f || (prefetchHandle2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                prefetchHandle2.markAsUrgent();
                return;
            }
            if (pagerMeasureResult.viewportStartOffset - ((MeasuredPage) CollectionsKt.first(pagerMeasureResult.visiblePagesInfo)).offset >= (-f) || (prefetchHandle = this.currentPrefetchHandle) == null) {
                return;
            }
            prefetchHandle.markAsUrgent();
        }
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return scroll$suspendImpl(this, mutatePriority, function2, continuation);
    }

    public final void snapToItem$foundation(float f, boolean z, int i) {
        PagerScrollPosition pagerScrollPosition = this.scrollPosition;
        pagerScrollPosition.currentPage$delegate.setIntValue(i);
        pagerScrollPosition.nearestRangeState.update(i);
        pagerScrollPosition.currentPageOffsetFraction$delegate.setFloatValue(f);
        pagerScrollPosition.lastKnownCurrentPageKey = null;
        if (!z) {
            ObservableScopeInvalidator.m169invalidateScopeimpl(this.measurementScopeInvalidator);
            return;
        }
        LayoutNode layoutNode = (LayoutNode) this.remeasurement$delegate.getValue();
        if (layoutNode != null) {
            layoutNode.forceRemeasure();
        }
    }
}
