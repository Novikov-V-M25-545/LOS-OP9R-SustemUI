package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                EditTileKt.EditModeTopBar((Function0) this.f$0, (Modifier) this.f$1, (Function3) this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
                break;
            case 1:
                ((Integer) obj2).getClass();
                EditTileKt.CurrentTilesGridHeader((EditTileListState) this.f$0, (MutableSelectionState) this.f$2, (Modifier) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
                break;
            default:
                ((Integer) obj2).getClass();
                EditTileKt.AutoScrollGrid((EditTileListState) this.f$0, (ScrollState) this.f$1, (PaddingValues) this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
