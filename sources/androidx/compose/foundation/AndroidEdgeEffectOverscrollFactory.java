package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidEdgeEffectOverscrollFactory implements OverscrollFactory {
    public Context context;
    public Density density;
    public long glowColor;
    public PaddingValuesImpl glowDrawPadding;

    @Override // androidx.compose.foundation.OverscrollFactory
    public final OverscrollEffect createOverscrollEffect() {
        Context context = this.context;
        Density density = this.density;
        long j = this.glowColor;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = new AndroidEdgeEffectOverscrollEffect();
        androidEdgeEffectOverscrollEffect.density = density;
        androidEdgeEffectOverscrollEffect.pointerPosition = 9205357640488583168L;
        int iM445toArgb8_81llA = ColorKt.m445toArgb8_81llA(j);
        EdgeEffectWrapper edgeEffectWrapper = new EdgeEffectWrapper();
        edgeEffectWrapper.context = context;
        edgeEffectWrapper.glowColor = iM445toArgb8_81llA;
        edgeEffectWrapper.size = 0L;
        VarHandle.storeStoreFence();
        androidEdgeEffectOverscrollEffect.edgeEffectWrapper = edgeEffectWrapper;
        androidEdgeEffectOverscrollEffect.redrawSignal = new ParcelableSnapshotMutableState(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
        androidEdgeEffectOverscrollEffect.invalidationEnabled = true;
        androidEdgeEffectOverscrollEffect.containerSize = 0L;
        androidEdgeEffectOverscrollEffect.pointerId = -1L;
        AndroidEdgeEffectOverscrollEffect$pointerInputNode$1 androidEdgeEffectOverscrollEffect$pointerInputNode$1 = new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1();
        androidEdgeEffectOverscrollEffect$pointerInputNode$1.this$0 = androidEdgeEffectOverscrollEffect;
        VarHandle.storeStoreFence();
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(androidEdgeEffectOverscrollEffect$pointerInputNode$1);
        StretchOverscrollNode stretchOverscrollNode = new StretchOverscrollNode();
        stretchOverscrollNode.overscrollEffect = androidEdgeEffectOverscrollEffect;
        stretchOverscrollNode.edgeEffectWrapper = edgeEffectWrapper;
        stretchOverscrollNode.delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode);
        VarHandle.storeStoreFence();
        androidEdgeEffectOverscrollEffect.node = stretchOverscrollNode;
        VarHandle.storeStoreFence();
        return androidEdgeEffectOverscrollEffect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AndroidEdgeEffectOverscrollFactory.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AndroidEdgeEffectOverscrollFactory androidEdgeEffectOverscrollFactory = (AndroidEdgeEffectOverscrollFactory) obj;
        if (!Intrinsics.areEqual(this.context, androidEdgeEffectOverscrollFactory.context) || !Intrinsics.areEqual(this.density, androidEdgeEffectOverscrollFactory.density)) {
            return false;
        }
        long j = this.glowColor;
        long j2 = androidEdgeEffectOverscrollFactory.glowColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && this.glowDrawPadding.equals(androidEdgeEffectOverscrollFactory.glowDrawPadding);
    }

    public final int hashCode() {
        int iHashCode = (this.density.hashCode() + (this.context.hashCode() * 31)) * 31;
        long j = this.glowColor;
        int i = Color.$r8$clinit;
        return this.glowDrawPadding.hashCode() + Scale$$ExternalSyntheticOutline0.m(iHashCode, 31, j);
    }
}
