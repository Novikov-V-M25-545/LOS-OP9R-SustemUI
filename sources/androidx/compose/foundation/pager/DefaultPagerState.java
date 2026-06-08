package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultPagerState extends PagerState {
    public static final SaverKt.AnonymousClass1 Saver = ListSaverKt.listSaver(new DefaultPagerState$$ExternalSyntheticLambda0(), new DefaultPagerState$$ExternalSyntheticLambda1());
    public final ParcelableSnapshotMutableState pageCountState;

    public DefaultPagerState(int i, float f, Function0 function0) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            InlineClassHelperKt.throwIllegalArgumentException("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.upDownDifference$delegate = SnapshotStateKt.mutableStateOf$default(Offset.m379boximpl(0L));
        PagerScrollPosition pagerScrollPosition = new PagerScrollPosition();
        pagerScrollPosition.state = this;
        pagerScrollPosition.currentPage$delegate = new ParcelableSnapshotMutableIntState(i);
        pagerScrollPosition.currentPageOffsetFraction$delegate = new ParcelableSnapshotMutableFloatState(f);
        pagerScrollPosition.nearestRangeState = new LazyLayoutNearestRangeState(i, 30, 100);
        VarHandle.storeStoreFence();
        this.scrollPosition = pagerScrollPosition;
        this.firstVisiblePage = i;
        this.maxScrollOffset = Long.MAX_VALUE;
        int i2 = 0;
        PagerState$$ExternalSyntheticLambda0 pagerState$$ExternalSyntheticLambda0 = new PagerState$$ExternalSyntheticLambda0(i2);
        pagerState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollableState = ScrollableStateKt.ScrollableState(pagerState$$ExternalSyntheticLambda0);
        int i3 = 1;
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = new ParcelableSnapshotMutableState(PagerStateKt.EmptyLayoutInfo, NeverEqualPolicy.INSTANCE);
        this.density = PagerStateKt.UnitDensity;
        this.internalInteractionSource = InteractionSourceKt.MutableInteractionSource();
        this.programmaticScrollTargetPage$delegate = new ParcelableSnapshotMutableIntState(-1);
        this.settledPageState$delegate = new ParcelableSnapshotMutableIntState(i);
        PagerState$$ExternalSyntheticLambda1 pagerState$$ExternalSyntheticLambda1 = new PagerState$$ExternalSyntheticLambda1(i2);
        pagerState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        StructuralEqualityPolicy structuralEqualityPolicy = StructuralEqualityPolicy.INSTANCE;
        this.settledPage$delegate = SnapshotStateKt.derivedStateOf(structuralEqualityPolicy, pagerState$$ExternalSyntheticLambda1);
        PagerState$$ExternalSyntheticLambda1 pagerState$$ExternalSyntheticLambda12 = new PagerState$$ExternalSyntheticLambda1(i3);
        pagerState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        SnapshotStateKt.derivedStateOf(structuralEqualityPolicy, pagerState$$ExternalSyntheticLambda12);
        PagerState$$ExternalSyntheticLambda0 pagerState$$ExternalSyntheticLambda02 = new PagerState$$ExternalSyntheticLambda0(i3);
        pagerState$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.prefetchState = new LazyLayoutPrefetchState(pagerState$$ExternalSyntheticLambda02);
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.remeasurement$delegate = SnapshotStateKt.mutableStateOf$default(null);
        PagerState$remeasurementModifier$1 pagerState$remeasurementModifier$1 = new PagerState$remeasurementModifier$1();
        pagerState$remeasurementModifier$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.remeasurementModifier = pagerState$remeasurementModifier$1;
        this.premeasureConstraints = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        this.pinnedPages = new LazyLayoutPinnedItemList();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m168constructorimpl$default();
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m168constructorimpl$default();
        Boolean bool = Boolean.FALSE;
        this.canScrollForward$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.canScrollBackward$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.isLastScrollForwardState = SnapshotStateKt.mutableStateOf$default(bool);
        this.isLastScrollBackwardState = SnapshotStateKt.mutableStateOf$default(bool);
        this.pageCountState = SnapshotStateKt.mutableStateOf$default(function0);
    }

    @Override // androidx.compose.foundation.pager.PagerState
    public final int getPageCount() {
        return ((Number) ((Function0) this.pageCountState.getValue()).invoke()).intValue();
    }
}
