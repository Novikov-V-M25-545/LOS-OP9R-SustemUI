package com.android.systemui.settings;

import android.os.Bundle;
import android.os.IRemoteCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IRemoteCallback f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IRemoteCallback iRemoteCallback = this.f$0;
        if (iRemoteCallback != null) {
            iRemoteCallback.sendResult((Bundle) null);
        }
        return Unit.INSTANCE;
    }
}
