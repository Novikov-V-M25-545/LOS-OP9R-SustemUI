package com.android.systemui.assist;

import android.os.Bundle;
import android.os.IBinder;
import com.android.internal.app.IVoiceInteractionSessionShowCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AssistManager$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AssistManager f$0;
    public /* synthetic */ Bundle f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AssistManager assistManager = this.f$0;
        assistManager.mAssistUtils.showSessionForActiveService(this.f$1, 4, assistManager.mContext.getAttributionTag(), (IVoiceInteractionSessionShowCallback) null, (IBinder) null);
    }
}
