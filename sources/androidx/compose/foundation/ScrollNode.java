package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollNode extends Modifier.Node implements LayoutModifierNode, SemanticsModifierNode {
    public boolean isVertical;
    public ScrollState state;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        SemanticsPropertiesKt.setTraversalGroup(semanticsConfiguration);
        ScrollNode$$ExternalSyntheticLambda1 scrollNode$$ExternalSyntheticLambda1 = new ScrollNode$$ExternalSyntheticLambda1(0);
        scrollNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ScrollNode$$ExternalSyntheticLambda1 scrollNode$$ExternalSyntheticLambda12 = new ScrollNode$$ExternalSyntheticLambda1(1);
        scrollNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(scrollNode$$ExternalSyntheticLambda1, scrollNode$$ExternalSyntheticLambda12);
        if (this.isVertical) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
            KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[12];
            semanticsConfiguration.set(semanticsPropertyKey, scrollAxisRange);
        } else {
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.HorizontalScrollAxisRange;
            KProperty kProperty2 = SemanticsPropertiesKt.$$delegatedProperties[11];
            semanticsConfiguration.set(semanticsPropertyKey2, scrollAxisRange);
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        CheckScrollableContainerConstraintsKt.m38checkScrollableContainerConstraintsK40F9xA(j, this.isVertical ? Orientation.Vertical : Orientation.Horizontal);
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, this.isVertical ? Constraints.m726getMaxWidthimpl(j) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : Constraints.m725getMaxHeightimpl(j), 5, null));
        int i = placeableMo549measureBRTryo0.width;
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int i2 = i > iM726getMaxWidthimpl ? iM726getMaxWidthimpl : i;
        int i3 = placeableMo549measureBRTryo0.height;
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        int i4 = i3 > iM725getMaxHeightimpl ? iM725getMaxHeightimpl : i3;
        int i5 = placeableMo549measureBRTryo0.height - i4;
        int i6 = placeableMo549measureBRTryo0.width - i2;
        if (!this.isVertical) {
            i5 = i6;
        }
        ScrollState scrollState = this.state;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = scrollState.value$delegate;
        scrollState._maxValueState.setIntValue(i5);
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (parcelableSnapshotMutableIntState.getIntValue() > i5) {
                parcelableSnapshotMutableIntState.setIntValue(i5);
            }
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            this.state.viewportSize$delegate.setIntValue(this.isVertical ? i4 : i2);
            ScrollNode$$ExternalSyntheticLambda0 scrollNode$$ExternalSyntheticLambda0 = new ScrollNode$$ExternalSyntheticLambda0();
            scrollNode$$ExternalSyntheticLambda0.f$0 = this;
            scrollNode$$ExternalSyntheticLambda0.f$1 = i5;
            scrollNode$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, i2, i4, null, scrollNode$$ExternalSyntheticLambda0, 4, null);
        } catch (Throwable th) {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (!this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        if (this.isVertical) {
            i = Integer.MAX_VALUE;
        }
        return measurable.minIntrinsicWidth(i);
    }
}
