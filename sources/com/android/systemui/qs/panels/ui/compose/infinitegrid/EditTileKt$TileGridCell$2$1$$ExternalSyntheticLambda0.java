package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$TileGridCell$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ResizingState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ResizingState resizingState = this.f$0;
        switch (i) {
            case 0:
                return (ResizingState.ResizeOperation.TemporaryResizeOperation) resizingState.temporaryResizeOperation$delegate.getValue();
            default:
                return (ResizingState.ResizeOperation.FinalResizeOperation) resizingState.finalResizeOperation$delegate.getValue();
        }
    }
}
