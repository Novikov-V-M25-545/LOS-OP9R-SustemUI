package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda2 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Consumer f$0;
    public /* synthetic */ CastDetailsViewModel f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        this.f$0.accept(this.f$1);
        return false;
    }
}
