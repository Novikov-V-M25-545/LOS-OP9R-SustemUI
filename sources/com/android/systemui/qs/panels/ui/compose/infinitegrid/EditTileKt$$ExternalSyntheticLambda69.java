package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.compose.selection.TileState;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda69 implements Function2 {
    public /* synthetic */ EditTileViewModel f$0;
    public /* synthetic */ TileState f$1;
    public /* synthetic */ ResizingState f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ TileColors f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        EditTileKt.EditTile(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
