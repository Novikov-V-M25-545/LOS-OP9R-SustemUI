package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ RegionBoxState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pair pair;
        RegionBoxState regionBoxState = this.f$0;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        int i = pointerInputChange.type;
        long j = pointerInputChange.position;
        Rect rect = regionBoxState.getRect();
        if (rect == null) {
            pair = new Pair(DragMode.DRAWING, null);
        } else {
            ResizeZone resizeZoneM2547getResizeZone9oZHULk = regionBoxState.m2547getResizeZone9oZHULk(i, j);
            pair = resizeZoneM2547getResizeZone9oZHULk != null ? new Pair(DragMode.RESIZING, resizeZoneM2547getResizeZone9oZHULk) : rect.m388containsk4lQ0M(j) ? new Pair(DragMode.MOVING, null) : new Pair(DragMode.DRAWING, null);
        }
        DragMode dragMode = (DragMode) pair.component1();
        ResizeZone resizeZone = (ResizeZone) pair.component2();
        regionBoxState.dragMode$delegate.setValue(dragMode);
        regionBoxState.resizeZone$delegate.setValue(resizeZone);
        if (dragMode == DragMode.DRAWING) {
            regionBoxState.newBoxStartOffset$delegate.setValue(Offset.m379boximpl(j));
        }
        return Unit.INSTANCE;
    }
}
