package com.android.systemui.qs.external;

import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileServiceRequestController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ ComponentSystemUIDialog f$1;
    public /* synthetic */ TileServiceRequestController f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        ComponentSystemUIDialog componentSystemUIDialog = this.f$1;
        TileServiceRequestController tileServiceRequestController = this.f$2;
        if (Intrinsics.areEqual(str, (String) obj)) {
            componentSystemUIDialog.cancel();
        }
        tileServiceRequestController.dialogCanceller = null;
        return Unit.INSTANCE;
    }
}
