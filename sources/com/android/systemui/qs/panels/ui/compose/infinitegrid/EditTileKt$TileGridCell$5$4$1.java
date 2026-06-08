package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileKt$TileGridCell$5$4$1 implements Function0 {
    public /* synthetic */ Object $backgroundColor$delegate;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Color.m434boximpl(((Color) ((State) this.$backgroundColor$delegate).getValue()).value);
            default:
                return Color.m434boximpl(((TileColors) this.$backgroundColor$delegate).background);
        }
    }
}
