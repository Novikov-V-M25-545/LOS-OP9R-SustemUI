package com.android.app.displaylib;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisplayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                DisplayRepositoryImpl displayRepositoryImpl = this.f$0;
                displayRepositoryImpl.displayManager.unregisterDisplayListener((DisplayRepositoryImpl$allDisplayEvents$1$callback$1) this.f$1);
                break;
            default:
                DisplayRepositoryImpl displayRepositoryImpl2 = this.f$0;
                displayRepositoryImpl2.displayManager.unregisterDisplayListener((DisplayRepositoryImpl$connectedDisplayIds$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
