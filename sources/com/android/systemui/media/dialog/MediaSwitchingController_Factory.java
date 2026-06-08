package com.android.systemui.media.dialog;

import android.app.KeyguardManager;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.PowerExemptionManager;
import android.os.UserHandle;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.media.nearby.NearbyMediaDevicesManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaSwitchingController_Factory {
    public static MediaSwitchingController newInstance(Context context, String str, UserHandle userHandle, MediaSession.Token token, MediaSessionManager mediaSessionManager, LocalBluetoothManager localBluetoothManager, ActivityStarter activityStarter, CommonNotifCollection commonNotifCollection, DialogTransitionAnimator dialogTransitionAnimator, NearbyMediaDevicesManager nearbyMediaDevicesManager, AudioManager audioManager, PowerExemptionManager powerExemptionManager, KeyguardManager keyguardManager, SystemClock systemClock, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, UserTracker userTracker, JavaAdapter javaAdapter, AudioSharingRepository audioSharingRepository) {
        final MediaSwitchingController mediaSwitchingController = new MediaSwitchingController();
        mediaSwitchingController.mMediaDevicesLock = new Object();
        mediaSwitchingController.mInputMediaDevicesLock = new Object();
        mediaSwitchingController.mCachedMediaDevices = new CopyOnWriteArrayList();
        new CopyOnWriteArrayList();
        mediaSwitchingController.mNearbyDeviceInfoMap = new ConcurrentHashMap();
        mediaSwitchingController.mIsRefreshing = false;
        mediaSwitchingController.mNeedRefresh = false;
        mediaSwitchingController.mIsGroupListCollapsed = true;
        mediaSwitchingController.mHasAdjustVolumeUserRestriction = false;
        mediaSwitchingController.mGroupSelectedItems = null;
        mediaSwitchingController.mInAudioSharing = false;
        mediaSwitchingController.mAudioShareJob = null;
        MediaSwitchingController.AnonymousClass1 anonymousClass1 = new MediaSwitchingController.AnonymousClass1();
        VarHandle.storeStoreFence();
        mediaSwitchingController.mInputDeviceCallback = anonymousClass1;
        mediaSwitchingController.mCb = new MediaController.Callback() { // from class: com.android.systemui.media.dialog.MediaSwitchingController.2
            public AnonymousClass2() {
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) MediaSwitchingController.this.mCallback;
                Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
                MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(2);
                mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
                VarHandle.storeStoreFence();
                handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                int state = playbackState == null ? 1 : playbackState.getState();
                MediaSwitchingController mediaSwitchingController2 = MediaSwitchingController.this;
                if (mediaSwitchingController2.mCurrentState == state) {
                    return;
                }
                if (state == 1) {
                    MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) mediaSwitchingController2.mCallback;
                    if (mediaOutputBaseDialog.isShowing()) {
                        mediaOutputBaseDialog.dismiss();
                    }
                }
                MediaSwitchingController.this.mCurrentState = state;
            }
        };
        mediaSwitchingController.mContext = context;
        mediaSwitchingController.mPackageName = str;
        mediaSwitchingController.mMediaSessionManager = mediaSessionManager;
        mediaSwitchingController.mLocalBluetoothManager = localBluetoothManager;
        mediaSwitchingController.mActivityStarter = activityStarter;
        mediaSwitchingController.mNotifCollection = commonNotifCollection;
        mediaSwitchingController.mAudioManager = audioManager;
        mediaSwitchingController.mPowerExemptionManager = powerExemptionManager;
        mediaSwitchingController.mKeyGuardManager = keyguardManager;
        mediaSwitchingController.mClock = systemClock;
        mediaSwitchingController.mUserTracker = userTracker;
        mediaSwitchingController.mToken = token;
        mediaSwitchingController.mVolumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        InfoMediaManager infoMediaManagerCreateInstance = InfoMediaManager.createInstance(context, str, userHandle, localBluetoothManager, token);
        mediaSwitchingController.mInfoMediaManager = infoMediaManagerCreateInstance;
        mediaSwitchingController.mLocalMediaManager = new LocalMediaManager(context, localBluetoothManager, infoMediaManagerCreateInstance);
        MediaOutputMetricLogger mediaOutputMetricLogger = new MediaOutputMetricLogger();
        mediaOutputMetricLogger.mContext = context;
        mediaOutputMetricLogger.mPackageName = str;
        VarHandle.storeStoreFence();
        mediaSwitchingController.mMetricLogger = mediaOutputMetricLogger;
        OutputMediaItemListProxy outputMediaItemListProxy = new OutputMediaItemListProxy();
        outputMediaItemListProxy.mContext = context;
        outputMediaItemListProxy.mOutputMediaItemList = new CopyOnWriteArrayList();
        outputMediaItemListProxy.mSelectedMediaItems = new CopyOnWriteArrayList();
        outputMediaItemListProxy.mSuggestedMediaItems = new CopyOnWriteArrayList();
        outputMediaItemListProxy.mSpeakersAndDisplaysMediaItems = new CopyOnWriteArrayList();
        VarHandle.storeStoreFence();
        mediaSwitchingController.mOutputMediaItemListProxy = outputMediaItemListProxy;
        mediaSwitchingController.mDialogTransitionAnimator = dialogTransitionAnimator;
        mediaSwitchingController.mNearbyMediaDevicesManager = nearbyMediaDevicesManager;
        MediaOutputColorSchemeSystem mediaOutputColorSchemeSystem = new MediaOutputColorSchemeSystem();
        mediaOutputColorSchemeSystem.mContext = context;
        VarHandle.storeStoreFence();
        mediaSwitchingController.mMediaOutputColorScheme = mediaOutputColorSchemeSystem;
        MediaOutputColorSchemeLegacySystem mediaOutputColorSchemeLegacySystem = new MediaOutputColorSchemeLegacySystem();
        mediaOutputColorSchemeLegacySystem.mContext = context;
        VarHandle.storeStoreFence();
        mediaSwitchingController.mMediaOutputColorSchemeLegacy = mediaOutputColorSchemeLegacySystem;
        mediaSwitchingController.mJavaAdapter = javaAdapter;
        mediaSwitchingController.mAudioSharingRepository = audioSharingRepository;
        VarHandle.storeStoreFence();
        return mediaSwitchingController;
    }
}
