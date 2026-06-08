package com.android.systemui.qs.external;

import com.android.systemui.qs.external.TileServiceRequestController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileServiceRequestController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TileServiceRequestController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileServiceRequestController tileServiceRequestController = this.f$0;
        TileServiceRequestController.TileServiceRequestCommand tileServiceRequestCommand = new TileServiceRequestController.TileServiceRequestCommand();
        tileServiceRequestCommand.this$0 = tileServiceRequestController;
        VarHandle.storeStoreFence();
        return tileServiceRequestCommand;
    }
}
