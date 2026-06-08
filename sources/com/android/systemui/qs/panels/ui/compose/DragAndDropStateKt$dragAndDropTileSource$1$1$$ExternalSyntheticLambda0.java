package com.android.systemui.qs.panels.ui.compose;

import android.content.ClipData;
import androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode;
import androidx.compose.runtime.State;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.unit.IntSizeKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SizedTile f$0;
    public /* synthetic */ DragType f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ LegacyDragAndDropSourceNode.AnonymousClass1.C00001 f$3;
    public /* synthetic */ State f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SizedTile sizedTile = this.f$0;
        DragType dragType = this.f$1;
        Function0 function0 = this.f$2;
        LegacyDragAndDropSourceNode.AnonymousClass1.C00001 c00001 = this.f$3;
        State state = this.f$4;
        if (((EditTileListState) ((DragAndDropState) state.getValue())).getDragInProgress()) {
            throw new IllegalStateException("Check failed.");
        }
        EditTileListState editTileListState = (EditTileListState) ((DragAndDropState) state.getValue());
        editTileListState.draggedCell$delegate.setValue(sizedTile);
        editTileListState.dragType$delegate.setValue(dragType);
        function0.invoke();
        ClipData clipData = new ClipData("tilespec", new String[]{"qstile/tilespec"}, new ClipData.Item(((EditTileViewModel) sizedTile.getTile()).tileSpec.getSpec()));
        DragAndDropTransferData dragAndDropTransferData = new DragAndDropTransferData();
        dragAndDropTransferData.clipData = clipData;
        VarHandle.storeStoreFence();
        c00001.$dragAndDropModifierNode.m344drag12SF9DM(dragAndDropTransferData, IntSizeKt.m764toSizeozmzZPI(c00001.$$delegate_0.mo51getSizeYbymL2g()), c00001.this$0.drawDragDecoration);
        return Unit.INSTANCE;
    }
}
