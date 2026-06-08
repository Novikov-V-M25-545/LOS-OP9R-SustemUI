package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SwipeToRevealKt$SwipeToReveal$2$2$1 implements MeasurePolicy {
    public /* synthetic */ Density $density;
    public /* synthetic */ OffsetOverscrollEffect $foregroundContentEffect;
    public /* synthetic */ SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 $revealedContentBoxWidth;
    public /* synthetic */ RevealedContentDragController $revealedContentDragController;
    public /* synthetic */ OffsetOverscrollEffect $revealedContentEffect;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 = this.$revealedContentBoxWidth;
        if (list.size() != 1) {
            throw new IllegalStateException("Check failed.");
        }
        Placeable placeableMo549measureBRTryo0 = ((Measurable) list.get(0)).mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null));
        swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1.value = placeableMo549measureBRTryo0.getMeasuredWidth();
        boolean z = SwipeToRevealKt.SwipeToReveal$lambda$11$revealAmount(swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1, this.$revealedContentDragController, this.$density, this.$foregroundContentEffect, this.$revealedContentEffect) >= 0.0f;
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 = new SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0();
        swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0, 4, null);
    }
}
