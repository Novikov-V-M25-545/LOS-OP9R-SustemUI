package com.android.systemui.media.remedia.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaInteractorImpl {
    public static final Intent settingsIntent = new Intent("android.settings.ACTION_MEDIA_CONTROLS_SETTINGS");
    public final ActivityIntentHelper activityIntentHelper;
    public final ActivityStarter activityStarter;
    public final KeyguardStateController keyguardStateController;
    public final NotificationLockscreenUserManager lockscreenUserManager;
    public final MediaDataProcessor mediaDataProcessor;
    public final MediaOutputDialogManager mediaOutputDialogManager;
    public final MediaRepositoryImpl repository;

    public MediaInteractorImpl(MediaRepositoryImpl mediaRepositoryImpl, MediaDataProcessor mediaDataProcessor, KeyguardStateController keyguardStateController, ActivityStarter activityStarter, ActivityIntentHelper activityIntentHelper, NotificationLockscreenUserManager notificationLockscreenUserManager, MediaOutputDialogManager mediaOutputDialogManager) {
        this.repository = mediaRepositoryImpl;
        this.mediaDataProcessor = mediaDataProcessor;
        this.keyguardStateController = keyguardStateController;
        this.activityStarter = activityStarter;
        this.activityIntentHelper = activityIntentHelper;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.mediaOutputDialogManager = mediaOutputDialogManager;
    }

    public static final MediaActionModel access$getMediaActionModel(MediaInteractorImpl mediaInteractorImpl, MediaAction mediaAction) {
        mediaInteractorImpl.getClass();
        Drawable drawable = mediaAction.icon;
        if (drawable == null) {
            return MediaActionModel.None.INSTANCE;
        }
        CharSequence charSequence = mediaAction.contentDescription;
        Icon.Loaded loaded = new Icon.Loaded(drawable, charSequence != null ? new ContentDescription.Loaded(charSequence.toString()) : null, (Integer) null, 12);
        MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = new MediaInteractorImpl$$ExternalSyntheticLambda1();
        mediaInteractorImpl$$ExternalSyntheticLambda1.f$0 = mediaAction;
        VarHandle.storeStoreFence();
        MediaActionModel.Action action = new MediaActionModel.Action();
        action.icon = loaded;
        action.onClick = mediaInteractorImpl$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return action;
    }

    public final List getSessions() {
        SnapshotStateList<MediaDataModel> snapshotStateList = this.repository.currentMedia;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
        for (MediaDataModel mediaDataModel : snapshotStateList) {
            MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = new MediaInteractorImpl$toMediaSessionModel$1();
            mediaInteractorImpl$toMediaSessionModel$1.$dataModel = mediaDataModel;
            mediaInteractorImpl$toMediaSessionModel$1.this$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(mediaInteractorImpl$toMediaSessionModel$1);
        }
        return arrayList;
    }

    public final boolean launchOverLockscreen(Expandable expandable, PendingIntent pendingIntent) {
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            return false;
        }
        if (!this.activityIntentHelper.wouldPendingShowOverLockscreen(pendingIntent, ((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).mCurrentUserId)) {
            return false;
        }
        try {
            if (expandable != null) {
                this.activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, null, expandable.activityTransitionController(31, null, null, true));
                return true;
            }
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            return true;
        } catch (PendingIntent.CanceledException unused) {
            Log.e("MediaInteractor", "pending intent was canceled");
            return true;
        }
    }

    public final void openMediaSettings() {
        this.activityStarter.startActivity(settingsIntent, true);
    }
}
