package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda55 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ TileGridCell f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ MutableSelectionState f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda11 f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        TileGridCell tileGridCell = this.f$1;
        String str2 = this.f$2;
        MutableSelectionState mutableSelectionState = this.f$3;
        String str3 = this.f$4;
        String str4 = this.f$5;
        String str5 = this.f$6;
        MutableState mutableState = this.f$7;
        EditTileKt$$ExternalSyntheticLambda11 editTileKt$$ExternalSyntheticLambda11 = this.f$8;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, str);
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, tileGridCell.tile.label.text);
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            EditTileKt$$ExternalSyntheticLambda56 editTileKt$$ExternalSyntheticLambda56 = new EditTileKt$$ExternalSyntheticLambda56(1);
            editTileKt$$ExternalSyntheticLambda56.f$0 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda56.f$1 = tileGridCell;
            VarHandle.storeStoreFence();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CustomAccessibilityAction(str2, editTileKt$$ExternalSyntheticLambda56));
            if (mutableSelectionState.getPlacementEnabled()) {
                EditTileKt$$ExternalSyntheticLambda56 editTileKt$$ExternalSyntheticLambda562 = new EditTileKt$$ExternalSyntheticLambda56(2);
                editTileKt$$ExternalSyntheticLambda562.f$0 = mutableSelectionState;
                editTileKt$$ExternalSyntheticLambda562.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str3, editTileKt$$ExternalSyntheticLambda562));
            } else {
                EditTileKt$$ExternalSyntheticLambda22 editTileKt$$ExternalSyntheticLambda22 = new EditTileKt$$ExternalSyntheticLambda22(2);
                editTileKt$$ExternalSyntheticLambda22.f$0 = editTileKt$$ExternalSyntheticLambda11;
                editTileKt$$ExternalSyntheticLambda22.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str4, editTileKt$$ExternalSyntheticLambda22));
                EditTileKt$$ExternalSyntheticLambda56 editTileKt$$ExternalSyntheticLambda563 = new EditTileKt$$ExternalSyntheticLambda56(3);
                editTileKt$$ExternalSyntheticLambda563.f$0 = mutableSelectionState;
                editTileKt$$ExternalSyntheticLambda563.f$1 = tileGridCell;
                VarHandle.storeStoreFence();
                listMutableListOf.add(new CustomAccessibilityAction(str5, editTileKt$$ExternalSyntheticLambda563));
            }
            SemanticsPropertiesKt.setCustomActions(semanticsConfiguration, listMutableListOf);
        }
        return Unit.INSTANCE;
    }
}
