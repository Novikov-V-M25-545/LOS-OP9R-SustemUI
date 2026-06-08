package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        State state = this.f$0;
        if (!((EditTileListState) ((DragAndDropState) state.getValue())).getDragInProgress()) {
            throw new IllegalStateException("Check failed.");
        }
        EditTileListState editTileListState = (EditTileListState) ((DragAndDropState) state.getValue());
        editTileListState.draggedCell$delegate.setValue(null);
        editTileListState.m2525setDraggedPositionk4lQ0M(9205357640488583168L);
        editTileListState.dragType$delegate.setValue(null);
        editTileListState.regenerateGrid();
        return Unit.INSTANCE;
    }
}
