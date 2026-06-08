package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonTileKt$LargeTileLabels$2$1$1 implements ColorProducer {
    public /* synthetic */ State $animatedLabelColor$delegate;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* JADX INFO: renamed from: invoke-0d7_KjU */
    public final long mo260invoke0d7_KjU() {
        switch (this.$r8$classId) {
        }
        return ((Color) this.$animatedLabelColor$delegate.getValue()).value;
    }
}
