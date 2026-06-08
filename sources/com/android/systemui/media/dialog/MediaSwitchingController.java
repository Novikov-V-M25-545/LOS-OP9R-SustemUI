package com.android.systemui.media.dialog;

import android.R;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.INearbyMediaDevicesProvider;
import android.media.INearbyMediaDevicesUpdateCallback;
import android.media.MediaRoute2Info;
import android.media.NearbyDevice;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerExemptionManager;
import android.util.Log;
import android.view.View;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.InputRouteManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.media.nearby.NearbyMediaDevicesManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSwitchingController implements LocalMediaManager.DeviceCallback, INearbyMediaDevicesUpdateCallback {
    public static final boolean DEBUG = Log.isLoggable("MediaSwitchingController", 3);
    public ActivityStarter mActivityStarter;
    public AudioManager mAudioManager;
    public Job mAudioShareJob;
    public AudioSharingRepository mAudioSharingRepository;
    List mCachedMediaDevices;
    Callback mCallback;
    MediaController.Callback mCb;
    public SystemClock mClock;
    public Context mContext;
    public int mCurrentState;
    public DialogTransitionAnimator mDialogTransitionAnimator;
    public Boolean mGroupSelectedItems;
    public boolean mHasAdjustVolumeUserRestriction;
    public boolean mInAudioSharing;
    public InfoMediaManager mInfoMediaManager;
    InputRouteManager.InputDeviceCallback mInputDeviceCallback;
    public Object mInputMediaDevicesLock;
    InputRouteManager mInputRouteManager;
    public boolean mIsGroupListCollapsed;
    boolean mIsRefreshing;
    public JavaAdapter mJavaAdapter;
    public KeyguardManager mKeyGuardManager;
    public LocalBluetoothManager mLocalBluetoothManager;
    LocalMediaManager mLocalMediaManager;
    public MediaController mMediaController;
    public Object mMediaDevicesLock;
    public MediaOutputColorScheme mMediaOutputColorScheme;
    public MediaOutputColorSchemeLegacy mMediaOutputColorSchemeLegacy;
    public MediaSessionManager mMediaSessionManager;
    MediaOutputMetricLogger mMetricLogger;
    public Map mNearbyDeviceInfoMap;
    public NearbyMediaDevicesManager mNearbyMediaDevicesManager;
    boolean mNeedRefresh;
    public CommonNotifCollection mNotifCollection;
    public OutputMediaItemListProxy mOutputMediaItemListProxy;
    public String mPackageName;
    public PowerExemptionManager mPowerExemptionManager;
    public long mStartTime;
    public MediaSession.Token mToken;
    public UserTracker mUserTracker;
    public VolumePanelGlobalStateInteractor mVolumePanelGlobalStateInteractor;

    /* JADX INFO: renamed from: com.android.systemui.media.dialog.MediaSwitchingController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements InputRouteManager.InputDeviceCallback {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
    }

    public static boolean isActiveRemoteDevice(MediaDevice mediaDevice) {
        List<String> features;
        MediaRoute2Info mediaRoute2Info = mediaDevice.mRouteInfo;
        if (mediaRoute2Info == null) {
            Log.w("MediaDevice", "Unable to get features. RouteInfo is empty");
            features = new ArrayList<>();
        } else {
            features = mediaRoute2Info.getFeatures();
        }
        return features.contains("android.media.route.feature.REMOTE_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_AUDIO_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_VIDEO_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_GROUP_PLAYBACK");
    }

    public final IBinder asBinder() {
        return null;
    }

    public final void buildMediaItems(List list) {
        synchronized (this.mMediaDevicesLock) {
            try {
                boolean z = false;
                if (!InfoMediaManager.Api34Impl.preferRouteListingOrdering(this.mLocalMediaManager.mInfoMediaManager.getRouteListingPreference())) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        MediaDevice mediaDevice = (MediaDevice) it.next();
                        if (this.mNearbyDeviceInfoMap.containsKey(mediaDevice.getId())) {
                            mediaDevice.mRangeZone = ((Integer) this.mNearbyDeviceInfoMap.get(mediaDevice.getId())).intValue();
                        }
                    }
                    List list2 = list.stream().filter(new MediaSwitchingController$$ExternalSyntheticLambda1(0)).toList();
                    list.removeAll(list2);
                    list.sort(Comparator.naturalOrder());
                    list.addAll(0, list2);
                }
                if (list.stream().anyMatch(new MediaSwitchingController$$ExternalSyntheticLambda1(3)) && !isCurrentConnectedDeviceRemote()) {
                    z = true;
                }
                MediaDevice currentConnectedDevice = z ? null : this.mLocalMediaManager.getCurrentConnectedDevice();
                ((SystemClockImpl) this.mClock).getClass();
                if (android.os.SystemClock.elapsedRealtime() - this.mStartTime <= 2000) {
                    this.mOutputMediaItemListProxy.clear();
                }
                this.mOutputMediaItemListProxy.updateMediaDevices(list, currentConnectedDevice, z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearMediaItemList() {
        this.mOutputMediaItemListProxy.clear();
    }

    public final Drawable getDeviceIconDrawable(MediaDevice mediaDevice) {
        Drawable icon = mediaDevice.getIcon();
        if (icon != null) {
            return icon;
        }
        if (DEBUG) {
            Log.d("MediaSwitchingController", "getDeviceIconCompat() device : " + mediaDevice.getName() + ", drawable is null");
        }
        return this.mContext.getDrawable(R.drawable.ic_btn_square_browser_zoom_page_overview);
    }

    public final boolean hasGroupPlayback() {
        return this.mOutputMediaItemListProxy.getOutputMediaItemList().stream().filter(new MediaSwitchingController$$ExternalSyntheticLambda1(2)).toList().size() > 1;
    }

    public final boolean isAnyDeviceTransferring() {
        synchronized (this.mMediaDevicesLock) {
            try {
                for (MediaItem mediaItem : (CopyOnWriteArrayList) this.mOutputMediaItemListProxy.getOutputMediaItemList()) {
                    if (mediaItem.mMediaDeviceOptional.isPresent() && ((MediaDevice) mediaItem.mMediaDeviceOptional.get()).mState == 1) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCurrentConnectedDeviceRemote() {
        MediaDevice currentConnectedDevice = this.mLocalMediaManager.getCurrentConnectedDevice();
        return currentConnectedDevice != null && isActiveRemoteDevice(currentConnectedDevice);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceAttributesChanged() {
        MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) this.mCallback;
        Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
        MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(3);
        mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
        VarHandle.storeStoreFence();
        handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        boolean z = true;
        if (!this.mOutputMediaItemListProxy.isEmpty() && this.mIsRefreshing) {
            synchronized (this.mMediaDevicesLock) {
                this.mNeedRefresh = true;
                this.mCachedMediaDevices.clear();
                this.mCachedMediaDevices.addAll(list);
            }
            return;
        }
        buildMediaItems(list);
        if (this.mGroupSelectedItems == null) {
            if (hasGroupPlayback()) {
                InfoMediaManager infoMediaManager = this.mLocalMediaManager.mInfoMediaManager;
                for (RoutingSessionInfo routingSessionInfo : infoMediaManager.getRoutingSessionsForPackage()) {
                    if (!routingSessionInfo.isSystemSession() && routingSessionInfo.getVolumeHandling() != 0) {
                        break;
                    }
                }
                Log.d("InfoMediaManager", "No routing session for " + infoMediaManager.mPackageName);
                z = false;
                this.mGroupSelectedItems = Boolean.valueOf(z);
            } else {
                z = false;
                this.mGroupSelectedItems = Boolean.valueOf(z);
            }
        }
        MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) this.mCallback;
        Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
        MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(0);
        mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
        VarHandle.storeStoreFence();
        handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
    }

    public final void onDevicesUpdated(List list) {
        this.mNearbyDeviceInfoMap.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NearbyDevice nearbyDevice = (NearbyDevice) it.next();
            this.mNearbyDeviceInfoMap.put(nearbyDevice.getMediaRoute2Id(), Integer.valueOf(nearbyDevice.getRangeZone()));
        }
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.mNearbyMediaDevicesManager;
        nearbyMediaDevicesManager.activeCallbacks.remove(this);
        Iterator it2 = nearbyMediaDevicesManager.providers.iterator();
        while (it2.hasNext()) {
            ((INearbyMediaDevicesProvider) it2.next()).unregisterNearbyDevicesCallback(this);
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onRequestFailed(int i) {
        int i2;
        MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) this.mCallback;
        Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
        int i3 = 3;
        MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(3);
        mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
        VarHandle.storeStoreFence();
        handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
        MediaOutputMetricLogger mediaOutputMetricLogger = this.mMetricLogger;
        ArrayList arrayList = new ArrayList(this.mOutputMediaItemListProxy.getOutputMediaItemList());
        if (MediaOutputMetricLogger.DEBUG) {
            mediaOutputMetricLogger.getClass();
            Log.e("MediaOutputMetricLogger", "logRequestFailed - " + i);
        }
        if (mediaOutputMetricLogger.mSourceDevice == null && mediaOutputMetricLogger.mTargetDevice == null) {
            return;
        }
        mediaOutputMetricLogger.updateLoggingMediaItemCount(arrayList);
        int loggingDeviceType = MediaOutputMetricLogger.getLoggingDeviceType(mediaOutputMetricLogger.mSourceDevice);
        int loggingDeviceType2 = MediaOutputMetricLogger.getLoggingDeviceType(mediaOutputMetricLogger.mTargetDevice);
        if (i == 1) {
            i2 = 2;
        } else if (i == 2) {
            i2 = i3;
        } else if (i != 3) {
            i3 = i != 4 ? 0 : 5;
            i2 = i3;
        } else {
            i2 = 4;
        }
        SysUiStatsLog.write(loggingDeviceType, loggingDeviceType2, 0, i2, mediaOutputMetricLogger.getLoggingPackageName(), mediaOutputMetricLogger.mWiredDeviceCount, mediaOutputMetricLogger.mConnectedBluetoothDeviceCount, mediaOutputMetricLogger.mRemoteDeviceCount, mediaOutputMetricLogger.mTargetDevice.isSuggestedDevice(), MediaDevice.Api34Impl.hasOngoingSession(mediaOutputMetricLogger.mTargetDevice.mRlpItem), mediaOutputMetricLogger.mTargetDevice.getSuggestionProvider());
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice) {
        MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) this.mCallback;
        Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
        MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(3);
        mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
        VarHandle.storeStoreFence();
        handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
        MediaOutputMetricLogger mediaOutputMetricLogger = this.mMetricLogger;
        String string = mediaDevice.toString();
        ArrayList arrayList = new ArrayList(this.mOutputMediaItemListProxy.getOutputMediaItemList());
        if (MediaOutputMetricLogger.DEBUG) {
            mediaOutputMetricLogger.getClass();
            Log.d("MediaOutputMetricLogger", "logOutputSuccess - selected device: ".concat(string));
        }
        if (mediaOutputMetricLogger.mSourceDevice == null && mediaOutputMetricLogger.mTargetDevice == null) {
            return;
        }
        mediaOutputMetricLogger.updateLoggingMediaItemCount(arrayList);
        SysUiStatsLog.write(MediaOutputMetricLogger.getLoggingDeviceType(mediaOutputMetricLogger.mSourceDevice), MediaOutputMetricLogger.getLoggingDeviceType(mediaOutputMetricLogger.mTargetDevice), 1, 1, mediaOutputMetricLogger.getLoggingPackageName(), mediaOutputMetricLogger.mWiredDeviceCount, mediaOutputMetricLogger.mConnectedBluetoothDeviceCount, mediaOutputMetricLogger.mRemoteDeviceCount, mediaOutputMetricLogger.mTargetDevice.isSuggestedDevice(), MediaDevice.Api34Impl.hasOngoingSession(mediaOutputMetricLogger.mTargetDevice.mRlpItem), mediaOutputMetricLogger.mTargetDevice.getSuggestionProvider());
    }

    public final void startActivity(Intent intent, DialogTransitionAnimator.AnonymousClass1 anonymousClass1) {
        this.mVolumePanelGlobalStateInteractor.setVisible(false);
        this.mActivityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) anonymousClass1);
    }

    public final void tryToLaunchInAppRoutingIntent(View view, String str) {
        ComponentName linkedItemComponentName = InfoMediaManager.Api34Impl.getLinkedItemComponentName(this.mLocalMediaManager.mInfoMediaManager.getRouteListingPreference());
        if (linkedItemComponentName != null) {
            DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
            dialogTransitionAnimator.getClass();
            DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, view);
            Intent intent = new Intent("android.media.action.TRANSFER_MEDIA");
            intent.setComponent(linkedItemComponentName);
            intent.putExtra("android.media.extra.ROUTE_ID", str);
            intent.addFlags(268435456);
            ((MediaOutputBaseDialog) this.mCallback).mBroadcastSender.closeSystemDialogs();
            startActivity(intent, anonymousClass1CreateActivityTransitionController$default);
        }
    }
}
