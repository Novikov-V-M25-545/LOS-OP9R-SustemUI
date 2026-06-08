package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ RegionBoxState f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RegionBoxState regionBoxState = this.f$0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = regionBoxState.resizeZone$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = regionBoxState.rect$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = regionBoxState.newBoxStartOffset$delegate;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        pointerInputChange.consume();
        long j = pointerInputChange.position;
        long j2 = ((Offset) obj2).packedValue;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = regionBoxState.screenHeight$delegate;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = regionBoxState.screenWidth$delegate;
        Rect rect = regionBoxState.getRect();
        int iOrdinal = regionBoxState.getDragMode().ordinal();
        if (iOrdinal == 0) {
            float fCoerceIn = RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)), 0.0f, parcelableSnapshotMutableFloatState2.getFloatValue());
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(RangesKt.coerceIn(Float.intBitsToFloat((int) (j & 4294967295L)), 0.0f, parcelableSnapshotMutableFloatState.getFloatValue()))) & 4294967295L) | (Float.floatToRawIntBits(fCoerceIn) << 32);
            int i = (int) (jFloatToRawIntBits >> 32);
            int i2 = (int) (jFloatToRawIntBits & 4294967295L);
            parcelableSnapshotMutableState2.setValue(new Rect(Math.min(Float.intBitsToFloat((int) (((Offset) parcelableSnapshotMutableState3.getValue()).packedValue >> 32)), Float.intBitsToFloat(i)), Math.min(Float.intBitsToFloat((int) (((Offset) parcelableSnapshotMutableState3.getValue()).packedValue & 4294967295L)), Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat((int) (((Offset) parcelableSnapshotMutableState3.getValue()).packedValue >> 32)), Float.intBitsToFloat(i)), Math.max(Float.intBitsToFloat((int) (((Offset) parcelableSnapshotMutableState3.getValue()).packedValue & 4294967295L)), Float.intBitsToFloat(i2))));
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (rect != null && ((ResizeZone) parcelableSnapshotMutableState.getValue()) != null) {
                ResizeZone resizeZone = (ResizeZone) parcelableSnapshotMutableState.getValue();
                resizeZone.getClass();
                parcelableSnapshotMutableState2.setValue(resizeZone.mo2548processResizeDragYqVAtuI(rect, j2, regionBoxState.minSizePx, parcelableSnapshotMutableFloatState2.getFloatValue(), parcelableSnapshotMutableFloatState.getFloatValue()));
            }
        } else if (rect != null) {
            float f = rect.top;
            float f2 = rect.left;
            long jM384plusMKHz9U = Offset.m384plusMKHz9U(rect.m393getTopLeftF1C5BW0(), j2);
            parcelableSnapshotMutableState2.setValue(rect.translate(RangesKt.coerceIn(Float.intBitsToFloat((int) (jM384plusMKHz9U >> 32)), 0.0f, parcelableSnapshotMutableFloatState2.getFloatValue() - (rect.right - f2)) - f2, RangesKt.coerceIn(Float.intBitsToFloat((int) (jM384plusMKHz9U & 4294967295L)), 0.0f, parcelableSnapshotMutableFloatState.getFloatValue() - (rect.bottom - f)) - f));
        }
        return Unit.INSTANCE;
    }
}
