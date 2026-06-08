package androidx.compose.foundation.layout;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedHeightModifier extends InspectorValueInfo implements LayoutModifier, ModifierLocalConsumer {
    public static final /* synthetic */ int $r8$clinit = 0;
    public WindowInsets insets;
    public ParcelableSnapshotMutableState unconsumedInsets$delegate;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DerivedHeightModifier) && Intrinsics.areEqual(this.insets, ((DerivedHeightModifier) obj).insets);
    }

    public final int hashCode() {
        return WindowInsetsSizeKt.bottomCalc.hashCode() + (this.insets.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult mo108measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int bottom = ((WindowInsets) this.unconsumedInsets$delegate.getValue()).getBottom(measureScope);
        if (bottom == 0) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new DerivedHeightModifier$$ExternalSyntheticLambda0(), 4, null);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, bottom, bottom, 3, null));
        int i = placeableMo549measureBRTryo0.width;
        DerivedHeightModifier$$ExternalSyntheticLambda1 derivedHeightModifier$$ExternalSyntheticLambda1 = new DerivedHeightModifier$$ExternalSyntheticLambda1();
        derivedHeightModifier$$ExternalSyntheticLambda1.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, bottom, null, derivedHeightModifier$$ExternalSyntheticLambda1, 4, null);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public final void onModifierLocalsUpdated(ModifierLocalReadScope modifierLocalReadScope) {
        this.unconsumedInsets$delegate.setValue(WindowInsetsKt.exclude(this.insets, (WindowInsets) modifierLocalReadScope.getCurrent(WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets)));
    }
}
