package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.provider.DebugModeFilterProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DebugModeFilterProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DebugModeFilterProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DebugModeFilterProvider debugModeFilterProvider = this.f$0;
        DebugModeFilterProvider.NotifFilterCommand notifFilterCommand = new DebugModeFilterProvider.NotifFilterCommand();
        notifFilterCommand.this$0 = debugModeFilterProvider;
        VarHandle.storeStoreFence();
        return notifFilterCommand;
    }
}
