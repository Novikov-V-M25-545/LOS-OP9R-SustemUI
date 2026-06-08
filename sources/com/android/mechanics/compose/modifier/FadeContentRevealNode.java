package com.android.mechanics.compose.modifier;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FadeContentRevealNode extends DelegatingNode implements ApproachLayoutModifierNode, CompositionLocalConsumerModifierNode {
    public float deltaY;
    public ParcelableSnapshotMutableFloatState layoutOffsetY$delegate;
    public ParcelableSnapshotMutableFloatState lookAheadHeight$delegate;

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    public final MeasureResult mo545approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        FadeContentRevealNode$$ExternalSyntheticLambda1 fadeContentRevealNode$$ExternalSyntheticLambda1 = new FadeContentRevealNode$$ExternalSyntheticLambda1();
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$0 = placeableMo549measureBRTryo0;
        fadeContentRevealNode$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, i, i2, null, fadeContentRevealNode$$ExternalSyntheticLambda1, 4, null);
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
            Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
            int i = placeableMo549measureBRTryo0.width;
            int i2 = placeableMo549measureBRTryo0.height;
            FadeContentRevealNode$$ExternalSyntheticLambda2 fadeContentRevealNode$$ExternalSyntheticLambda2 = new FadeContentRevealNode$$ExternalSyntheticLambda2(2);
            fadeContentRevealNode$$ExternalSyntheticLambda2.f$0 = placeableMo549measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, i, i2, null, fadeContentRevealNode$$ExternalSyntheticLambda2, 4, null);
        }
        Placeable placeableMo549measureBRTryo02 = measurable.mo549measureBRTryo0(j);
        this.lookAheadHeight$delegate.setFloatValue(placeableMo549measureBRTryo02.height);
        int i3 = placeableMo549measureBRTryo02.width;
        int i4 = placeableMo549measureBRTryo02.height;
        FadeContentRevealNode$$ExternalSyntheticLambda2 fadeContentRevealNode$$ExternalSyntheticLambda22 = new FadeContentRevealNode$$ExternalSyntheticLambda2(0);
        fadeContentRevealNode$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i3, i4, null, fadeContentRevealNode$$ExternalSyntheticLambda22, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        TraversableNodeKt.findNearestAncestor(this, "MotionDriverNode");
        throw new IllegalStateException("Did you forget to add the `motionDriver()` modifier to a parent Composable?");
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
    }
}
