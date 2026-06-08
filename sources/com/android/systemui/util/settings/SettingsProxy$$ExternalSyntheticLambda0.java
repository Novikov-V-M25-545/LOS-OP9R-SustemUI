package com.android.systemui.util.settings;

import android.database.ContentObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SettingsProxy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SettingsProxy f$0;
    public /* synthetic */ ContentObserver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterContentObserverSync(this.f$1);
        return Unit.INSTANCE;
    }
}
