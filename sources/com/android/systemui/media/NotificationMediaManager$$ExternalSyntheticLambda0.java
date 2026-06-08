package com.android.systemui.media;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NotificationMediaManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlaybackState playbackState;
        StatusBarNotification statusBarNotification;
        MediaController mediaController;
        MediaSession.Token token;
        PlaybackState playbackState2;
        int state = 0;
        switch (this.$r8$classId) {
            case 0:
                NotificationMediaManager notificationMediaManager = (NotificationMediaManager) this.f$0;
                KeyguardSliceProvider keyguardSliceProvider = (KeyguardSliceProvider) this.f$1;
                MediaController mediaController2 = notificationMediaManager.mMediaController;
                int state2 = (mediaController2 == null || (playbackState = mediaController2.getPlaybackState()) == null) ? 0 : playbackState.getState();
                Handler handler = notificationMediaManager.mHandler;
                NotificationMediaManager$$ExternalSyntheticLambda3 notificationMediaManager$$ExternalSyntheticLambda3 = new NotificationMediaManager$$ExternalSyntheticLambda3(0);
                notificationMediaManager$$ExternalSyntheticLambda3.f$0 = notificationMediaManager;
                notificationMediaManager$$ExternalSyntheticLambda3.f$1 = keyguardSliceProvider;
                notificationMediaManager$$ExternalSyntheticLambda3.f$2 = state2;
                VarHandle.storeStoreFence();
                handler.post(notificationMediaManager$$ExternalSyntheticLambda3);
                break;
            case 1:
                NotificationMediaManager notificationMediaManager2 = (NotificationMediaManager) this.f$0;
                List list = (List) this.f$1;
                notificationMediaManager2.getClass();
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        statusBarNotification = (StatusBarNotification) it.next();
                        if (statusBarNotification.getNotification().isMediaNotification() && (token = (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable("android.mediaSession", MediaSession.Token.class)) != null) {
                            mediaController = new MediaController(notificationMediaManager2.mContext, token);
                            PlaybackState playbackState3 = mediaController.getPlaybackState();
                            if (3 == (playbackState3 != null ? playbackState3.getState() : 0)) {
                            }
                        }
                    } else {
                        statusBarNotification = null;
                        mediaController = null;
                    }
                }
                if (mediaController != null) {
                    MediaController mediaController3 = notificationMediaManager2.mMediaController;
                    if (!(mediaController3 != mediaController ? mediaController3 == null ? false : mediaController3.controlsSameSession(mediaController) : true)) {
                        notificationMediaManager2.mMediaMetadata = null;
                        MediaController mediaController4 = notificationMediaManager2.mMediaController;
                        if (mediaController4 != null) {
                            mediaController4.unregisterCallback(notificationMediaManager2.mMediaListener);
                        }
                        notificationMediaManager2.mMediaController = mediaController;
                        mediaController.registerCallback(notificationMediaManager2.mMediaListener, notificationMediaManager2.mHandler);
                        notificationMediaManager2.mMediaMetadata = notificationMediaManager2.mMediaController.getMetadata();
                    }
                }
                if (statusBarNotification != null && !statusBarNotification.getKey().equals(notificationMediaManager2.mMediaNotificationKey)) {
                    notificationMediaManager2.mMediaNotificationKey = statusBarNotification.getKey();
                    break;
                }
                break;
            case 2:
                NotificationMediaManager notificationMediaManager3 = (NotificationMediaManager) this.f$0;
                ArrayList arrayList = (ArrayList) this.f$1;
                MediaController mediaController5 = notificationMediaManager3.mMediaController;
                if (mediaController5 != null && (playbackState2 = mediaController5.getPlaybackState()) != null) {
                    state = playbackState2.getState();
                }
                Handler handler2 = notificationMediaManager3.mHandler;
                NotificationMediaManager$$ExternalSyntheticLambda3 notificationMediaManager$$ExternalSyntheticLambda32 = new NotificationMediaManager$$ExternalSyntheticLambda3(1);
                notificationMediaManager$$ExternalSyntheticLambda32.f$0 = notificationMediaManager3;
                notificationMediaManager$$ExternalSyntheticLambda32.f$1 = arrayList;
                notificationMediaManager$$ExternalSyntheticLambda32.f$2 = state;
                VarHandle.storeStoreFence();
                handler2.post(notificationMediaManager$$ExternalSyntheticLambda32);
                break;
            default:
                NotificationMediaManager.this.mMediaMetadata = (MediaMetadata) this.f$1;
                break;
        }
    }
}
