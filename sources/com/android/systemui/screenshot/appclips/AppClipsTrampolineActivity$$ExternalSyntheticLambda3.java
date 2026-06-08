package com.android.systemui.screenshot.appclips;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import com.android.wm.shell.R;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsTrampolineActivity$$ExternalSyntheticLambda3 implements BiConsumer {
    public /* synthetic */ AppClipsTrampolineActivity f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AppClipsTrampolineActivity appClipsTrampolineActivity = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        Throwable th = (Throwable) obj2;
        String str = AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI;
        if (appClipsTrampolineActivity.isFinishing()) {
            return;
        }
        if (th != null) {
            Log.d("AppClipsTrampolineActivity", "Error querying app clips service", th);
            appClipsTrampolineActivity.setErrorResultAndFinish(iIntValue);
            return;
        }
        if (iIntValue != 0) {
            appClipsTrampolineActivity.setErrorResultAndFinish(iIntValue);
            return;
        }
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(appClipsTrampolineActivity.getString(R.string.config_screenshotAppClipsActivityComponent));
        String callingPackage = appClipsTrampolineActivity.getCallingPackage();
        try {
            appClipsTrampolineActivity.startActivity(new Intent().setComponent(componentNameUnflattenFromString).addFlags(268435456).putExtra(AppClipsTrampolineActivity.EXTRA_RESULT_RECEIVER, appClipsTrampolineActivity.mResultReceiver).putExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_NAME, callingPackage).putExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_TASK_ID, appClipsTrampolineActivity.getTaskId()));
            appClipsTrampolineActivity.mKillAppClipsBroadcastIntent = new Intent(AppClipsTrampolineActivity.ACTION_FINISH_FROM_TRAMPOLINE).setComponent(componentNameUnflattenFromString).setPackage(componentNameUnflattenFromString.getPackageName());
            appClipsTrampolineActivity.logScreenshotTriggeredUiEvent(callingPackage);
        } catch (ActivityNotFoundException unused) {
            appClipsTrampolineActivity.setErrorResultAndFinish(1);
        }
    }
}
