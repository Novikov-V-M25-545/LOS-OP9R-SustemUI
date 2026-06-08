package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.qs.panels.ui.compose.DragType;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ ScrollState f$1;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ MutableSelectionState f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ List f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditTileListState editTileListState = this.f$0;
        ScrollState scrollState = this.f$1;
        PaddingValues paddingValues = this.f$2;
        MutableSelectionState mutableSelectionState = this.f$3;
        Function1 function1 = this.f$4;
        List list = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous> (EditTile.kt:455)");
            }
            EditTileKt.AutoScrollGrid(editTileListState, scrollState, paddingValues, composer, 0);
            DragType dragType = (DragType) editTileListState.dragType$delegate.getValue();
            boolean zChangedInstance = composer.changedInstance(editTileListState) | composer.changed(scrollState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new EditTileKt$DefaultEditTileGrid$5$1$1$1(editTileListState, scrollState, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(composer, dragType, (Function2) objRememberedValue);
            EditTileKt$$ExternalSyntheticLambda7 editTileKt$$ExternalSyntheticLambda7 = new EditTileKt$$ExternalSyntheticLambda7();
            editTileKt$$ExternalSyntheticLambda7.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda7.f$1 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda7.f$2 = function1;
            editTileKt$$ExternalSyntheticLambda7.f$3 = list;
            VarHandle.storeStoreFence();
            EditTileKt.EditModeScrollableColumn(editTileListState, mutableSelectionState, paddingValues, scrollState, function1, null, ComposableLambdaKt.rememberComposableLambda(-965142939, true, editTileKt$$ExternalSyntheticLambda7, composer, 54), composer, 1572864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
