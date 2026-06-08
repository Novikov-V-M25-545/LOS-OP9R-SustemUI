package com.android.compose.modifiers;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SizeModifier extends InspectorValueInfo implements LayoutModifier {
    public final boolean enforceIncoming;
    public final Function1 maxHeight;
    public final Function1 maxWidth;
    public final Function1 minHeight;
    public final Function1 minWidth;

    public SizeModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        this.minWidth = function1;
        this.minHeight = function12;
        this.maxWidth = function13;
        this.maxHeight = function14;
        this.enforceIncoming = true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SizeModifier)) {
            return false;
        }
        SizeModifier sizeModifier = (SizeModifier) obj;
        return Intrinsics.areEqual(this.minWidth, sizeModifier.minWidth) && Intrinsics.areEqual(this.minHeight, sizeModifier.minHeight) && Intrinsics.areEqual(this.maxWidth, sizeModifier.maxWidth) && Intrinsics.areEqual(this.maxHeight, sizeModifier.maxHeight) && this.enforceIncoming == sizeModifier.enforceIncoming;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s$1, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m854getTargetConstraintsOenEA2s$1(androidx.compose.ui.layout.MeasureScope r8) {
        /*
            r7 = this;
            kotlin.jvm.functions.Function1 r0 = r7.maxWidth
            com.android.compose.modifiers.PaddingKt$$ExternalSyntheticLambda0 r1 = com.android.compose.modifiers.SizeKt.SizeUnspecified
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            if (r2 != 0) goto L1c
            java.lang.Object r0 = r0.invoke(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 >= 0) goto L1d
            r0 = r4
            goto L1d
        L1c:
            r0 = r3
        L1d:
            kotlin.jvm.functions.Function1 r2 = r7.maxHeight
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r5 != 0) goto L33
            java.lang.Object r2 = r2.invoke(r8)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 >= 0) goto L34
            r2 = r4
            goto L34
        L33:
            r2 = r3
        L34:
            kotlin.jvm.functions.Function1 r5 = r7.minWidth
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r6 != 0) goto L4f
            java.lang.Object r5 = r5.invoke(r8)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 <= r0) goto L49
            r5 = r0
        L49:
            if (r5 >= 0) goto L4c
            r5 = r4
        L4c:
            if (r5 == r3) goto L4f
            goto L50
        L4f:
            r5 = r4
        L50:
            kotlin.jvm.functions.Function1 r7 = r7.minHeight
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r1 != 0) goto L6b
            java.lang.Object r7 = r7.invoke(r8)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 <= r2) goto L65
            r7 = r2
        L65:
            if (r7 >= 0) goto L68
            r7 = r4
        L68:
            if (r7 == r3) goto L6b
            r4 = r7
        L6b:
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r5, r0, r4, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.modifiers.SizeModifier.m854getTargetConstraintsOenEA2s$1(androidx.compose.ui.layout.MeasureScope):long");
    }

    public final int hashCode() {
        return (this.maxHeight.hashCode() + ((this.maxWidth.hashCode() + ((this.minHeight.hashCode() + (this.minWidth.hashCode() * 31)) * 31)) * 31)) * 31;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM854getTargetConstraintsOenEA2s$1 = m854getTargetConstraintsOenEA2s$1(lookaheadCapablePlaceable);
        return Constraints.m723getHasFixedHeightimpl(jM854getTargetConstraintsOenEA2s$1) ? Constraints.m725getMaxHeightimpl(jM854getTargetConstraintsOenEA2s$1) : ConstraintsKt.m734constrainHeightK40F9xA(measurable.maxIntrinsicHeight(i), jM854getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM854getTargetConstraintsOenEA2s$1 = m854getTargetConstraintsOenEA2s$1(lookaheadCapablePlaceable);
        return Constraints.m724getHasFixedWidthimpl(jM854getTargetConstraintsOenEA2s$1) ? Constraints.m726getMaxWidthimpl(jM854getTargetConstraintsOenEA2s$1) : ConstraintsKt.m735constrainWidthK40F9xA(measurable.maxIntrinsicWidth(i), jM854getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo108measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.m733constrainN9IONVI(j, m854getTargetConstraintsOenEA2s$1(measureScope)));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        SizeModifier$$ExternalSyntheticLambda0 sizeModifier$$ExternalSyntheticLambda0 = new SizeModifier$$ExternalSyntheticLambda0();
        sizeModifier$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, sizeModifier$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM854getTargetConstraintsOenEA2s$1 = m854getTargetConstraintsOenEA2s$1(lookaheadCapablePlaceable);
        return Constraints.m723getHasFixedHeightimpl(jM854getTargetConstraintsOenEA2s$1) ? Constraints.m725getMaxHeightimpl(jM854getTargetConstraintsOenEA2s$1) : ConstraintsKt.m734constrainHeightK40F9xA(measurable.minIntrinsicHeight(i), jM854getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM854getTargetConstraintsOenEA2s$1 = m854getTargetConstraintsOenEA2s$1(lookaheadCapablePlaceable);
        return Constraints.m724getHasFixedWidthimpl(jM854getTargetConstraintsOenEA2s$1) ? Constraints.m726getMaxWidthimpl(jM854getTargetConstraintsOenEA2s$1) : ConstraintsKt.m735constrainWidthK40F9xA(measurable.minIntrinsicWidth(i), jM854getTargetConstraintsOenEA2s$1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SizeModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i) {
        int i2 = i & 1;
        PaddingKt$$ExternalSyntheticLambda0 paddingKt$$ExternalSyntheticLambda0 = SizeKt.SizeUnspecified;
        this(i2 != 0 ? paddingKt$$ExternalSyntheticLambda0 : function1, (i & 2) != 0 ? paddingKt$$ExternalSyntheticLambda0 : function12, (i & 4) != 0 ? paddingKt$$ExternalSyntheticLambda0 : function13, (i & 8) != 0 ? paddingKt$$ExternalSyntheticLambda0 : function14);
    }
}
