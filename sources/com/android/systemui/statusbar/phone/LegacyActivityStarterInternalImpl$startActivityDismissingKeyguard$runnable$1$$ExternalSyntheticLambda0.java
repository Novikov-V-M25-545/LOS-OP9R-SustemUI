package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityStartOptions f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ int[] f$2;
    public /* synthetic */ LegacyActivityStarterInternalImpl f$3;
    public /* synthetic */ UserHandle f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String action;
        ActivityStartOptions activityStartOptions = this.f$0;
        Intent intent = this.f$1;
        int[] iArr = this.f$2;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.f$3;
        UserHandle userHandle = this.f$4;
        ActivityOptions activityOptions = new ActivityOptions((Bundle) obj);
        if (activityStartOptions.getActivityOptions() != null) {
            activityOptions.update(activityStartOptions.getActivityOptions());
        }
        activityOptions.setDismissKeyguardIfInsecure();
        activityOptions.setDisallowEnterPictureInPictureWhileLaunching(activityStartOptions.getDisallowPipWhileLaunching());
        if ((intent == null || (action = intent.getAction()) == null) ? false : action.equals("android.media.action.STILL_IMAGE_CAMERA")) {
            activityOptions.setRotationAnimationHint(3);
        }
        if ("android.settings.panel.action.VOLUME".equals(intent.getAction())) {
            activityOptions.setDisallowEnterPictureInPictureWhileLaunching(true);
        }
        intent.collectExtraIntentKeys();
        try {
            IActivityTaskManager iActivityTaskManager = legacyActivityStarterInternalImpl.activityTaskManager;
            ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl = legacyActivityStarterInternalImpl.contextInteractor;
            iArr[0] = iActivityTaskManager.startActivityAsUser((IApplicationThread) null, shadeDialogContextInteractorImpl.getContext().getBasePackageName(), shadeDialogContextInteractorImpl.getContext().getAttributionTag(), intent, intent.resolveTypeIfNeeded(shadeDialogContextInteractorImpl.getContext().getContentResolver()), (IBinder) null, (String) null, 0, 268435456, (ProfilerInfo) null, activityOptions.toBundle(), userHandle.getIdentifier());
        } catch (RemoteException e) {
            Log.w("LegacyActivityStarterInternalImpl", "Unable to start activity", e);
        }
        return Integer.valueOf(iArr[0]);
    }
}
