package com.android.systemui.qs.external.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ TileRequestDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TileRequestDialogDelegate tileRequestDialogDelegate = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        tileRequestDialogDelegate.TileRequestDialogContent(systemUIDialog, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
