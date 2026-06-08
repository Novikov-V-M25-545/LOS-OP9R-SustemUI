package com.android.systemui.media.remedia.domain.interactor;

import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaInteractorImpl f$0;
    public /* synthetic */ MediaDataModel f$1;

    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PendingIntent pendingIntent;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                MediaInteractorImpl mediaInteractorImpl = this.f$0;
                MediaDataModel mediaDataModel = this.f$1;
                Expandable expandable = (Expandable) obj;
                Intent intent = MediaInteractorImpl.settingsIntent;
                MediaDeviceData mediaDeviceData = mediaDataModel.outputDevice;
                if (mediaDeviceData == null || (pendingIntent = mediaDeviceData.intent) == null) {
                    MediaOutputDialogManager.createAndShowWithController$default(mediaInteractorImpl.mediaOutputDialogManager, mediaDataModel.packageName, true, ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "media_output", expandable), null, mediaDataModel.token, 40);
                } else {
                    InstanceId instanceId = mediaDataModel.instanceId;
                    if (!pendingIntent.isActivity()) {
                        Log.w("MediaInteractor", "Device pending intent of instanceId=" + instanceId + " is not an activity.");
                    } else if (!mediaInteractorImpl.launchOverLockscreen(null, pendingIntent)) {
                        mediaInteractorImpl.activityStarter.postStartActivityDismissingKeyguard(pendingIntent);
                    }
                }
                break;
            default:
                MediaDataModel mediaDataModel2 = this.f$1;
                MediaInteractorImpl mediaInteractorImpl2 = this.f$0;
                Expandable expandable2 = (Expandable) obj;
                PendingIntent pendingIntent2 = mediaDataModel2.clickIntent;
                if (pendingIntent2 != null && !mediaInteractorImpl2.launchOverLockscreen(expandable2, pendingIntent2)) {
                    mediaInteractorImpl2.activityStarter.postStartActivityDismissingKeyguard(pendingIntent2, expandable2.activityTransitionController(31, null, null, true));
                }
                break;
        }
        return unit;
    }
}
