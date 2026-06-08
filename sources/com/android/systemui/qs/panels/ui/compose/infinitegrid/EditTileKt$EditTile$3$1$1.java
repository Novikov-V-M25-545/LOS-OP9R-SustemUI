package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileKt$EditTile$3$1$1 implements Function1 {
    public /* synthetic */ Object $colors;
    public /* synthetic */ Object $progress;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ EditTileKt$EditTile$3$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DrawScope.m492drawCircleVaOC9Bg$default((DrawScope) obj, ((TileColors) this.$colors).iconBackground, 0.0f, 0L, ((Number) ((Function0) this.$progress).invoke()).floatValue(), null, 0, 118);
                return Unit.INSTANCE;
            default:
                int iIntValue = ((Number) obj).intValue();
                return ((EditTileKt$$ExternalSyntheticLambda17) this.$colors).invoke(Integer.valueOf(iIntValue), ((SnapshotStateList) this.$progress).get(iIntValue));
        }
    }
}
