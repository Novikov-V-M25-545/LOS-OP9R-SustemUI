package com.android.wm.shell.common.pip;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.HandlerExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipMediaController {
    public ArrayList mActionListeners;
    public Context mContext;
    public HandlerExecutor mHandlerExecutor;
    public Handler mMainHandler;
    public PipMediaController$mMediaActionReceiver$1 mMediaActionReceiver;
    public MediaController mMediaController;
    public MediaSessionManager mMediaSessionManager;
    public ArrayList mMetadataListeners;
    public RemoteAction mNextAction;
    public RemoteAction mPauseAction;
    public RemoteAction mPlayAction;
    public PipMediaController$mPlaybackChangedListener$1 mPlaybackChangedListener;
    public RemoteAction mPrevAction;
    public PipMediaController$mSessionsChangedListener$1 mSessionsChangedListener;
    public ArrayList mTokenListeners;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ActionListener {
        void onMediaActionsChanged(List list);
    }

    public final RemoteAction getDefaultRemoteAction(int i, String str, int i2) {
        String string = this.mContext.getString(i);
        Intent intent = new Intent(str);
        intent.setPackage(this.mContext.getPackageName());
        return new RemoteAction(Icon.createWithResource(this.mContext, i2), string, string, PendingIntent.getBroadcast(this.mContext, 0, intent, 201326592));
    }

    public final List getMediaActions() {
        MediaController mediaController = this.mMediaController;
        if (mediaController == null) {
            return EmptyList.INSTANCE;
        }
        mediaController.getClass();
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        boolean zIsActive = playbackState.isActive();
        long actions = playbackState.getActions();
        this.mPrevAction.setEnabled((16 & actions) != 0);
        arrayList.add(this.mPrevAction);
        if (!zIsActive && (4 & actions) != 0) {
            arrayList.add(this.mPlayAction);
        } else if (zIsActive && (2 & actions) != 0) {
            arrayList.add(this.mPauseAction);
        }
        this.mNextAction.setEnabled((actions & 32) != 0);
        arrayList.add(this.mNextAction);
        return arrayList;
    }

    public final void resolveActiveMediaController(List list) {
        ComponentName componentName;
        if (list != null && (componentName = (ComponentName) PipUtils.getTopPipActivity(this.mContext).first) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                MediaController mediaController = (MediaController) list.get(i);
                if (Intrinsics.areEqual(mediaController.getPackageName(), componentName.getPackageName())) {
                    setActiveMediaController(mediaController);
                    return;
                }
            }
        }
        setActiveMediaController(null);
    }

    public final void setActiveMediaController(MediaController mediaController) {
        PipMediaController$mPlaybackChangedListener$1 pipMediaController$mPlaybackChangedListener$1 = this.mPlaybackChangedListener;
        if (Intrinsics.areEqual(mediaController, this.mMediaController)) {
            return;
        }
        MediaController mediaController2 = this.mMediaController;
        if (mediaController2 != null) {
            mediaController2.unregisterCallback(pipMediaController$mPlaybackChangedListener$1);
        }
        this.mMediaController = mediaController;
        if (mediaController != null) {
            mediaController.registerCallback(pipMediaController$mPlaybackChangedListener$1, this.mMainHandler);
        }
        if (!this.mActionListeners.isEmpty()) {
            List mediaActions = getMediaActions();
            ArrayList arrayList = this.mActionListeners;
            PipMediaController$notifyActionsChanged$1 pipMediaController$notifyActionsChanged$1 = new PipMediaController$notifyActionsChanged$1();
            pipMediaController$notifyActionsChanged$1.$actions = mediaActions;
            VarHandle.storeStoreFence();
            arrayList.forEach(pipMediaController$notifyActionsChanged$1);
        }
        MediaController mediaController3 = this.mMediaController;
        if (mediaController3 != null) {
            mediaController3.getMetadata();
        }
        if (!this.mMetadataListeners.isEmpty()) {
            ArrayList arrayList2 = this.mMetadataListeners;
            PipMediaController$notifyTokenChanged$1 pipMediaController$notifyTokenChanged$1 = new PipMediaController$notifyTokenChanged$1(1);
            VarHandle.storeStoreFence();
            arrayList2.forEach(pipMediaController$notifyTokenChanged$1);
        }
        MediaController mediaController4 = this.mMediaController;
        if (mediaController4 != null) {
            mediaController4.getSessionToken();
        }
        if (this.mTokenListeners.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = this.mTokenListeners;
        PipMediaController$notifyTokenChanged$1 pipMediaController$notifyTokenChanged$12 = new PipMediaController$notifyTokenChanged$1(0);
        VarHandle.storeStoreFence();
        arrayList3.forEach(pipMediaController$notifyTokenChanged$12);
    }
}
