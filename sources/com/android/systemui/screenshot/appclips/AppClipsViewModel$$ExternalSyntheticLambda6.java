package com.android.systemui.screenshot.appclips;

import android.util.Log;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SettableFuture f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsViewModel appClipsViewModel = this.f$0;
        int i = this.f$1;
        SettableFuture settableFuture = this.f$2;
        appClipsViewModel.getClass();
        try {
            settableFuture.set(appClipsViewModel.mAtmService.getTasks(Integer.MAX_VALUE, false, false, i).stream().map(new AppClipsViewModel$$ExternalSyntheticLambda10()).toList());
        } catch (Exception e) {
            Log.e("AppClipsViewModel", String.format("Error getting all tasks on displayId %d", Integer.valueOf(i)), e);
            settableFuture.set(Collections.EMPTY_LIST);
        }
    }
}
