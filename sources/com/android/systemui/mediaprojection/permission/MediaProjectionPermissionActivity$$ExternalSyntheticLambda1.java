package com.android.systemui.mediaprojection.permission;

import android.content.Intent;
import android.media.projection.IMediaProjection;
import android.media.projection.IMediaProjectionManager;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.statusbar.phone.AlertDialogWithDelegate;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionPermissionActivity$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ MediaProjectionPermissionActivity f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str;
        MediaProjectionPermissionActivity mediaProjectionPermissionActivity = this.f$0;
        boolean z = this.f$1;
        int i = MediaProjectionPermissionActivity.$r8$clinit;
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = ((BaseMediaProjectionPermissionDialogDelegate) obj).contentManager;
        if (baseMediaProjectionPermissionContentManager == null) {
            baseMediaProjectionPermissionContentManager = null;
        }
        ScreenShareOption screenShareOption = baseMediaProjectionPermissionContentManager.selectedScreenShareOption;
        int i2 = screenShareOption.mode;
        int i3 = screenShareOption.displayId;
        try {
            try {
                int i4 = mediaProjectionPermissionActivity.mUid;
                String str2 = mediaProjectionPermissionActivity.mPackageName;
                IMediaProjection projection = mediaProjectionPermissionActivity.mReviewGrantedConsentRequired ? MediaProjectionServiceHelper.service.getProjection(i4, str2) : null;
                if (projection == null) {
                    projection = MediaProjectionServiceHelper.service.createProjection(i4, str2, 0, false, i3);
                } else {
                    IMediaProjectionManager iMediaProjectionManager = MediaProjectionServiceHelper.service;
                }
                String str3 = "ShareToApp";
                if (i2 == 1) {
                    Intent intent = new Intent();
                    intent.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", projection.asBinder());
                    if (z) {
                        MediaProjectionAppSelectorActivity.ScreenShareType[] screenShareTypeArr = MediaProjectionAppSelectorActivity.ScreenShareType.$VALUES;
                        str = "SystemCast";
                    } else {
                        MediaProjectionAppSelectorActivity.ScreenShareType[] screenShareTypeArr2 = MediaProjectionAppSelectorActivity.ScreenShareType.$VALUES;
                        str = "ShareToApp";
                    }
                    intent.putExtra("screen_share_type", str);
                    mediaProjectionPermissionActivity.setResult(-1, intent);
                    mediaProjectionPermissionActivity.finish(1, projection);
                }
                if (i2 == 0) {
                    Intent intent2 = new Intent(mediaProjectionPermissionActivity, (Class<?>) MediaProjectionAppSelectorActivity.class);
                    intent2.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", projection.asBinder());
                    if (z) {
                        MediaProjectionAppSelectorActivity.ScreenShareType[] screenShareTypeArr3 = MediaProjectionAppSelectorActivity.ScreenShareType.$VALUES;
                        str3 = "SystemCast";
                    } else {
                        MediaProjectionAppSelectorActivity.ScreenShareType[] screenShareTypeArr4 = MediaProjectionAppSelectorActivity.ScreenShareType.$VALUES;
                    }
                    intent2.putExtra("screen_share_type", str3);
                    intent2.putExtra("launched_from_user_handle", UserHandle.getUserHandleForUid(mediaProjectionPermissionActivity.getLaunchedFromUid()));
                    intent2.putExtra("launched_from_host_uid", mediaProjectionPermissionActivity.getLaunchedFromUid());
                    intent2.putExtra("extra_media_projection_user_consent_required", mediaProjectionPermissionActivity.mReviewGrantedConsentRequired);
                    intent2.setFlags(33554432);
                    mediaProjectionPermissionActivity.mUserSelectingTask = true;
                    mediaProjectionPermissionActivity.startActivityAsUser(intent2, UserHandle.of(0));
                    mediaProjectionPermissionActivity.mStatusBarManager.collapsePanels();
                }
                AlertDialogWithDelegate alertDialogWithDelegate = mediaProjectionPermissionActivity.mDialog;
                if (alertDialogWithDelegate != null) {
                    alertDialogWithDelegate.dismiss();
                }
            } catch (RemoteException e) {
                Log.e("MediaProjectionPermissionActivity", "Error granting projection permission", e);
                mediaProjectionPermissionActivity.finishAsCancelled();
                AlertDialogWithDelegate alertDialogWithDelegate2 = mediaProjectionPermissionActivity.mDialog;
                if (alertDialogWithDelegate2 != null) {
                    alertDialogWithDelegate2.dismiss();
                }
            }
        } finally {
        }
    }
}
