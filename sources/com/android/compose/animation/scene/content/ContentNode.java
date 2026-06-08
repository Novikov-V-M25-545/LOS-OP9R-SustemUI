package com.android.compose.animation.scene.content;

import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;
import com.android.compose.ui.graphics.ContainerNode;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentNode extends DelegatingNode implements ApproachLayoutModifierNode {
    public ContainerNode containerDelegate;
    public Content content;
    public boolean isElevationPossible;

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    public final MeasureResult mo545approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        ContentNode$$ExternalSyntheticLambda0 contentNode$$ExternalSyntheticLambda0 = new ContentNode$$ExternalSyntheticLambda0(1);
        contentNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, i, i2, null, contentNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo546isMeasurementApproachInProgressozmzZPI(long j) {
        return false;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (!measureScope.isLookingAhead()) {
            throw new IllegalStateException("Check failed.");
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        this.content.targetSize$delegate.setValue(IntSize.m760boximpl((((long) placeableMo549measureBRTryo0.height) & 4294967295L) | (((long) placeableMo549measureBRTryo0.width) << 32)));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        ContentNode$$ExternalSyntheticLambda0 contentNode$$ExternalSyntheticLambda0 = new ContentNode$$ExternalSyntheticLambda0(0);
        contentNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, contentNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.content.targetSize$delegate.setValue(IntSize.m760boximpl(Element.SizeUnspecified));
    }
}
