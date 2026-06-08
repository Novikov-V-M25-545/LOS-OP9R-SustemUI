package com.android.wm.shell.apptoweb;

import android.app.assist.AssistContent;
import com.android.wm.shell.apptoweb.AssistContentRequester;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AssistContentRequester$AssistDataReceiver$onHandleAssistData$1 implements Runnable {
    public /* synthetic */ AssistContentRequester.Callback $callback;
    public /* synthetic */ AssistContent $content;

    @Override // java.lang.Runnable
    public final void run() {
        this.$callback.onAssistContentAvailable(this.$content);
    }
}
