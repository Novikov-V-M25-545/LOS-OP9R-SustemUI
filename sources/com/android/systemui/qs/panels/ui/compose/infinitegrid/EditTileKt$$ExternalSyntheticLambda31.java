package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda31 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.f$0;
        TileSpec tileSpec = (TileSpec) obj;
        switch (i) {
            case 0:
                EditAction.AddTile addTile = new EditAction.AddTile();
                addTile.tileSpec = tileSpec;
                VarHandle.storeStoreFence();
                function1.invoke(addTile);
                break;
            default:
                function1.invoke(new EditAction.RemoveTile(tileSpec));
                break;
        }
        return unit;
    }
}
