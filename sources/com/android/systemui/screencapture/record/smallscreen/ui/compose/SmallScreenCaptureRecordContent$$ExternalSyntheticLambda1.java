package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Rect rect = this.f$0;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
        switch (i) {
            case 0:
                androidx.compose.ui.geometry.Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
                rect.set((int) rectBoundsInWindow.left, (int) rectBoundsInWindow.top, (int) rectBoundsInWindow.right, (int) rectBoundsInWindow.bottom);
                break;
            default:
                androidx.compose.ui.geometry.Rect rectBoundsInWindow2 = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
                rect.set((int) rectBoundsInWindow2.left, (int) rectBoundsInWindow2.top, (int) rectBoundsInWindow2.right, (int) rectBoundsInWindow2.bottom);
                break;
        }
        return Unit.INSTANCE;
    }
}
