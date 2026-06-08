package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.media.remedia.ui.compose.Media;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaKt$RevealedContent$2$1 implements MeasurePolicy {
    public /* synthetic */ float $horizontalPadding;
    public /* synthetic */ Function0 $revealAmount;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Media.LayoutId layoutId = Media.LayoutId.CardRevealedContent;
        if (list.size() != 1) {
            throw new IllegalStateException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(list.size(), "Only one Measurable expected but there are actually ", " measurables. Use byLayoutId instead").toString());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Measurable measurable = (Measurable) it.next();
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), layoutId)) {
                Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
                int iMin = Math.min(placeableMo549measureBRTryo0.getMeasuredWidth() + (measureScope.mo52roundToPx0680j_4(this.$horizontalPadding) * 2), Constraints.m726getMaxWidthimpl(j));
                int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
                Function0 function0 = this.$revealAmount;
                MediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0 mediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0 = new MediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0();
                mediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0.f$0 = function0;
                mediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, iMin, iM725getMaxHeightimpl, null, mediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0, 4, null);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
