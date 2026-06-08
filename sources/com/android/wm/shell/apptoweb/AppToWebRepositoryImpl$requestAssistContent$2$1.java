package com.android.wm.shell.apptoweb;

import android.app.assist.AssistContent;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import kotlin.coroutines.SafeContinuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebRepositoryImpl$requestAssistContent$2$1 implements AssistContentRequester.Callback {
    public /* synthetic */ SafeContinuation $continuation;

    @Override // com.android.wm.shell.apptoweb.AssistContentRequester.Callback
    public final void onAssistContentAvailable(AssistContent assistContent) {
        this.$continuation.resumeWith(assistContent);
    }
}
