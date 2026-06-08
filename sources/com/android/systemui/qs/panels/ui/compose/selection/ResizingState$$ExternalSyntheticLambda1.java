package com.android.systemui.qs.panels.ui.compose.selection;

import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ResizingState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileSpec f$0;
    public /* synthetic */ ResizingState f$1;

    public /* synthetic */ ResizingState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new ResizingState.ResizeOperation.TemporaryResizeOperation(this.f$0, this.f$1.anchoredDraggableState.currentValue$delegate.getValue() == QSDragAnchor.Icon);
            default:
                return new ResizingState.ResizeOperation.FinalResizeOperation(this.f$0, this.f$1.anchoredDraggableState.settledValue$delegate.getValue() == QSDragAnchor.Icon);
        }
    }
}
