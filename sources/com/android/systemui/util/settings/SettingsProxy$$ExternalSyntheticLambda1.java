package com.android.systemui.util.settings;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SettingsProxy$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SettingsProxy f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ SettingsProxyExt$observerFlow$2$observer$1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SettingsProxy settingsProxy = this.f$0;
        String str = this.f$1;
        settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(str), this.f$2);
        return Unit.INSTANCE;
    }
}
