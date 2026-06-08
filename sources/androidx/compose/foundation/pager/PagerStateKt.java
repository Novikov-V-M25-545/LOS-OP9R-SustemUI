package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition$Start;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PagerStateKt {
    public static final float DefaultPositionThreshold = Dp.m739constructorimpl(56);
    public static final PagerMeasureResult EmptyLayoutInfo;
    public static final PagerStateKt$UnitDensity$1 UnitDensity;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        Orientation orientation = Orientation.Vertical;
        SnapPosition$Start snapPosition$Start = SnapPosition$Start.INSTANCE;
        PagerStateKt$EmptyLayoutInfo$1 pagerStateKt$EmptyLayoutInfo$1 = new PagerStateKt$EmptyLayoutInfo$1();
        pagerStateKt$EmptyLayoutInfo$1.alignmentLines = MapsKt.emptyMap();
        VarHandle.storeStoreFence();
        EmptyLayoutInfo = new PagerMeasureResult(emptyList, 0, 0, 0, 0, 0, 0, snapPosition$Start, pagerStateKt$EmptyLayoutInfo$1, CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE));
        PagerStateKt$UnitDensity$1 pagerStateKt$UnitDensity$1 = new PagerStateKt$UnitDensity$1();
        VarHandle.storeStoreFence();
        UnitDensity = pagerStateKt$UnitDensity$1;
    }

    public static final long calculateNewMaxScrollOffset(PagerMeasureResult pagerMeasureResult, int i) {
        int i2 = pagerMeasureResult.pageSpacing;
        int i3 = pagerMeasureResult.pageSize;
        long j = ((long) i) * ((long) (i2 + i3));
        int i4 = -pagerMeasureResult.viewportStartOffset;
        int i5 = pagerMeasureResult.afterContentPadding;
        long j2 = ((j + ((long) i4)) + ((long) i5)) - ((long) i2);
        int iM175getViewportSizeYbymL2g = (int) (pagerMeasureResult.orientation == Orientation.Horizontal ? pagerMeasureResult.m175getViewportSizeYbymL2g() >> 32 : pagerMeasureResult.m175getViewportSizeYbymL2g() & 4294967295L);
        long jCoerceIn = j2 - ((long) (iM175getViewportSizeYbymL2g - RangesKt.coerceIn(pagerMeasureResult.snapPosition.position(iM175getViewportSizeYbymL2g, i3, i4, i5), 0, iM175getViewportSizeYbymL2g)));
        if (jCoerceIn < 0) {
            return 0L;
        }
        return jCoerceIn;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.foundation.pager.DefaultPagerState rememberPagerState(kotlin.jvm.functions.Function0 r4, androidx.compose.runtime.Composer r5, int r6, int r7) {
        /*
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lb
            java.lang.String r7 = "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:89)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        Lb:
            r7 = 0
            java.lang.Object[] r0 = new java.lang.Object[r7]
            androidx.compose.runtime.saveable.SaverKt$Saver$1 r1 = androidx.compose.foundation.pager.DefaultPagerState.Saver
            r2 = r6 & 14
            r2 = r2 ^ 6
            r3 = 4
            if (r2 <= r3) goto L1d
            boolean r2 = r5.changed(r7)
            if (r2 != 0) goto L21
        L1d:
            r6 = r6 & 6
            if (r6 != r3) goto L23
        L21:
            r6 = 1
            goto L24
        L23:
            r6 = r7
        L24:
            r2 = 0
            boolean r2 = r5.changed(r2)
            r6 = r6 | r2
            boolean r2 = r5.changed(r4)
            r6 = r6 | r2
            java.lang.Object r2 = r5.rememberedValue()
            if (r6 != 0) goto L3d
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r2 != r6) goto L4c
        L3d:
            androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r7
            r2.f$2 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r2)
        L4c:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r5 = androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(r0, r1, r2, r5, r7)
            androidx.compose.foundation.pager.DefaultPagerState r5 = (androidx.compose.foundation.pager.DefaultPagerState) r5
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = r5.pageCountState
            r6.setValue(r4)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L62
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L62:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerStateKt.rememberPagerState(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.pager.DefaultPagerState");
    }
}
