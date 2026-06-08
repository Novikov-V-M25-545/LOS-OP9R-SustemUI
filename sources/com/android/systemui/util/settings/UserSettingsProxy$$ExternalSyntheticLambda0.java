package com.android.systemui.util.settings;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSettingsProxy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UserSettingsProxy f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ SettingsProxyExt$observerFlow$1$observer$1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.registerContentObserverForUserSync(this.f$1, this.f$2, this.f$3);
        return Unit.INSTANCE;
    }
}
