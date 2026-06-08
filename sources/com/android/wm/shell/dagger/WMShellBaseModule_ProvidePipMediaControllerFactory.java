package com.android.wm.shell.dagger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.HandlerExecutor;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipMediaController$mSessionsChangedListener$1;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidePipMediaControllerFactory implements Provider {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.wm.shell.common.pip.PipMediaController$mPlaybackChangedListener$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.BroadcastReceiver, com.android.wm.shell.common.pip.PipMediaController$mMediaActionReceiver$1] */
    public static PipMediaController providePipMediaController(Context context, Handler handler) {
        final PipMediaController pipMediaController = new PipMediaController();
        pipMediaController.mContext = context;
        pipMediaController.mMainHandler = handler;
        pipMediaController.mHandlerExecutor = new HandlerExecutor(handler);
        ?? r3 = new BroadcastReceiver() { // from class: com.android.wm.shell.common.pip.PipMediaController$mMediaActionReceiver$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action;
                if (pipMediaController.mMediaController == null || (action = intent.getAction()) == null) {
                    return;
                }
                switch (action.hashCode()) {
                    case 40376596:
                        if (action.equals("com.android.wm.shell.pip.NEXT")) {
                            MediaController mediaController = pipMediaController.mMediaController;
                            mediaController.getClass();
                            mediaController.getTransportControls().skipToNext();
                            break;
                        }
                        break;
                    case 40442197:
                        if (action.equals("com.android.wm.shell.pip.PLAY")) {
                            MediaController mediaController2 = pipMediaController.mMediaController;
                            mediaController2.getClass();
                            mediaController2.getTransportControls().play();
                            break;
                        }
                        break;
                    case 40448084:
                        if (action.equals("com.android.wm.shell.pip.PREV")) {
                            MediaController mediaController3 = pipMediaController.mMediaController;
                            mediaController3.getClass();
                            mediaController3.getTransportControls().skipToPrevious();
                            break;
                        }
                        break;
                    case 1253399509:
                        if (action.equals("com.android.wm.shell.pip.PAUSE")) {
                            MediaController mediaController4 = pipMediaController.mMediaController;
                            mediaController4.getClass();
                            mediaController4.getTransportControls().pause();
                            break;
                        }
                        break;
                }
            }
        };
        pipMediaController.mMediaActionReceiver = r3;
        pipMediaController.mPlaybackChangedListener = new MediaController.Callback() { // from class: com.android.wm.shell.common.pip.PipMediaController$mPlaybackChangedListener$1
            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                PipMediaController pipMediaController2 = pipMediaController;
                if (pipMediaController2.mMetadataListeners.isEmpty()) {
                    return;
                }
                ArrayList arrayList = pipMediaController2.mMetadataListeners;
                PipMediaController$notifyTokenChanged$1 pipMediaController$notifyTokenChanged$1 = new PipMediaController$notifyTokenChanged$1(1);
                VarHandle.storeStoreFence();
                arrayList.forEach(pipMediaController$notifyTokenChanged$1);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                PipMediaController pipMediaController2 = pipMediaController;
                if (pipMediaController2.mActionListeners.isEmpty()) {
                    return;
                }
                List mediaActions = pipMediaController2.getMediaActions();
                ArrayList arrayList = pipMediaController2.mActionListeners;
                PipMediaController$notifyActionsChanged$1 pipMediaController$notifyActionsChanged$1 = new PipMediaController$notifyActionsChanged$1();
                pipMediaController$notifyActionsChanged$1.$actions = mediaActions;
                VarHandle.storeStoreFence();
                arrayList.forEach(pipMediaController$notifyActionsChanged$1);
            }
        };
        PipMediaController$mSessionsChangedListener$1 pipMediaController$mSessionsChangedListener$1 = new PipMediaController$mSessionsChangedListener$1();
        pipMediaController$mSessionsChangedListener$1.this$0 = pipMediaController;
        VarHandle.storeStoreFence();
        pipMediaController.mSessionsChangedListener = pipMediaController$mSessionsChangedListener$1;
        pipMediaController.mActionListeners = new ArrayList();
        pipMediaController.mMetadataListeners = new ArrayList();
        pipMediaController.mTokenListeners = new ArrayList();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.wm.shell.pip.PLAY");
        intentFilter.addAction("com.android.wm.shell.pip.PAUSE");
        intentFilter.addAction("com.android.wm.shell.pip.NEXT");
        intentFilter.addAction("com.android.wm.shell.pip.PREV");
        context.registerReceiverForAllUsers(r3, intentFilter, "com.android.systemui.permission.SELF", handler, 2);
        pipMediaController.mPauseAction = pipMediaController.getDefaultRemoteAction(R.string.pip_pause, "com.android.wm.shell.pip.PAUSE", R.drawable.pip_ic_pause_white);
        pipMediaController.mPlayAction = pipMediaController.getDefaultRemoteAction(R.string.pip_play, "com.android.wm.shell.pip.PLAY", R.drawable.pip_ic_play_arrow_white);
        pipMediaController.mNextAction = pipMediaController.getDefaultRemoteAction(R.string.pip_skip_to_next, "com.android.wm.shell.pip.NEXT", R.drawable.pip_ic_skip_next_white);
        pipMediaController.mPrevAction = pipMediaController.getDefaultRemoteAction(R.string.pip_skip_to_prev, "com.android.wm.shell.pip.PREV", R.drawable.pip_ic_skip_previous_white);
        pipMediaController.mMediaSessionManager = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
        VarHandle.storeStoreFence();
        return pipMediaController;
    }
}
