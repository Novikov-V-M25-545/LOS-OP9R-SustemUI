package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Rect rect = this.f$0;
                return IntOffset.m748boximpl((((long) (MathKt.roundToInt(rect.right - rect.left) - this.f$1)) << 32) | (((long) 0) & 4294967295L));
            case 1:
                Rect rect2 = this.f$0;
                return IntOffset.m748boximpl((((long) (MathKt.roundToInt(rect2.bottom - rect2.top) - this.f$1)) & 4294967295L) | (((long) 0) << 32));
            default:
                Rect rect3 = this.f$0;
                int i = this.f$1;
                return IntOffset.m748boximpl((((long) (MathKt.roundToInt(rect3.right - rect3.left) - i)) << 32) | (((long) (MathKt.roundToInt(rect3.bottom - rect3.top) - i)) & 4294967295L));
        }
    }
}
