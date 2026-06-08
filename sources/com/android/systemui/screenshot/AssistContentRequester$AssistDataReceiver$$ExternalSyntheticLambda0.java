package com.android.systemui.screenshot;

import android.app.assist.AssistContent;
import com.android.systemui.screenshot.AssistContentRequester;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AssistContentRequester.Callback f$0;
    public /* synthetic */ AssistContent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onAssistContentAvailable(this.f$1);
    }
}
