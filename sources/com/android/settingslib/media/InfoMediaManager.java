package com.android.settingslib.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.SuggestedDeviceInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.HandlerThread;
import android.os.Process;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.LocalMediaManager;
import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InfoMediaManager {
    public static final boolean DEBUG = Log.isLoggable("InfoMediaManager", 3);
    public final LocalBluetoothManager mBluetoothManager;
    public HandlerThread mCallbackHandlerThread;
    public final Context mContext;
    public MediaDevice mCurrentConnectedDevice;
    public MediaController.PlaybackInfo mLastKnownPlaybackInfo;
    public MediaController mMediaController;
    public final String mPackageName;
    public final Object mLock = new Object();
    public final List mMediaDevices = new ArrayList();
    public final Set mCallbacks = new CopyOnWriteArraySet();
    public final Map mSuggestedDeviceMap = new HashMap();
    public final MediaControllerCallback mMediaControllerCallback = new MediaControllerCallback();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Api34Impl {
        public static List arrangeRouteListByPreference(List list, List list2, RouteListingPreference routeListingPreference) {
            List<RouteListingPreference.Item> items = routeListingPreference.getItems();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashSet hashSet = new HashSet();
            if (preferRouteListingOrdering(routeListingPreference)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(((MediaRoute2Info) it.next()).getId());
                }
                for (RouteListingPreference.Item item : items) {
                    if (hashSet.contains(item.getRouteId())) {
                        linkedHashSet.add(item.getRouteId());
                    }
                }
            }
            if (linkedHashSet.size() != list.size()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(((MediaRoute2Info) it2.next()).getId());
                }
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) it3.next();
                if (mediaRoute2Info.isSystemRoute()) {
                    linkedHashSet.add(mediaRoute2Info.getId());
                }
            }
            Map map = (Map) Stream.concat(list.stream(), list2.stream()).collect(Collectors.toMap(new InfoMediaManager$$ExternalSyntheticLambda0(2), Function.identity(), new InfoMediaManager$Api34Impl$$ExternalSyntheticLambda1()));
            Iterator<RouteListingPreference.Item> it4 = items.iterator();
            while (it4.hasNext()) {
                MediaRoute2Info mediaRoute2Info2 = (MediaRoute2Info) map.get(it4.next().getRouteId());
                if (mediaRoute2Info2 != null) {
                    linkedHashSet.add(mediaRoute2Info2.getId());
                }
            }
            Stream stream = linkedHashSet.stream();
            Objects.requireNonNull(map);
            InfoMediaManager$Api34Impl$$ExternalSyntheticLambda2 infoMediaManager$Api34Impl$$ExternalSyntheticLambda2 = new InfoMediaManager$Api34Impl$$ExternalSyntheticLambda2();
            infoMediaManager$Api34Impl$$ExternalSyntheticLambda2.f$0 = map;
            VarHandle.storeStoreFence();
            return (List) stream.map(infoMediaManager$Api34Impl$$ExternalSyntheticLambda2).collect(Collectors.toList());
        }

        public static List filterDuplicatedIds(List list) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) it.next();
                if (Collections.disjoint(mediaRoute2Info.getDeduplicationIds(), hashSet)) {
                    arrayList.add(mediaRoute2Info);
                    hashSet.addAll(mediaRoute2Info.getDeduplicationIds());
                }
            }
            return arrayList;
        }

        public static ComponentName getLinkedItemComponentName(RouteListingPreference routeListingPreference) {
            if (routeListingPreference == null) {
                return null;
            }
            return routeListingPreference.getLinkedItemComponentName();
        }

        public static boolean preferRouteListingOrdering(RouteListingPreference routeListingPreference) {
            return (routeListingPreference == null || routeListingPreference.getUseSystemOrdering()) ? false : true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaControllerCallback extends MediaController.Callback {
        public MediaControllerCallback() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            if (playbackInfo.getPlaybackType() != InfoMediaManager.this.mLastKnownPlaybackInfo.getPlaybackType() || !TextUtils.equals(playbackInfo.getVolumeControlId(), InfoMediaManager.this.mLastKnownPlaybackInfo.getVolumeControlId())) {
                InfoMediaManager.this.refreshDevices();
            }
            InfoMediaManager.this.mLastKnownPlaybackInfo = playbackInfo;
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            InfoMediaManager infoMediaManager = InfoMediaManager.this;
            infoMediaManager.mMediaController = null;
            infoMediaManager.refreshDevices();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class PackageNotAvailableException extends Exception {
        public PackageNotAvailableException(String str) {
            super(str);
        }
    }

    public InfoMediaManager(Context context, String str, LocalBluetoothManager localBluetoothManager, MediaController mediaController) {
        this.mContext = context;
        this.mBluetoothManager = localBluetoothManager;
        this.mPackageName = str;
        this.mMediaController = mediaController;
        if (mediaController != null) {
            this.mLastKnownPlaybackInfo = mediaController.getPlaybackInfo();
        }
    }

    public static InfoMediaManager createInstance(Context context, String str, UserHandle userHandle, LocalBluetoothManager localBluetoothManager, MediaSession.Token token) {
        Context context2;
        LocalBluetoothManager localBluetoothManager2;
        MediaController mediaController = token != null ? new MediaController(context, token) : null;
        if (TextUtils.isEmpty(str)) {
            str = context.getPackageName();
        }
        String str2 = str;
        if (userHandle == null) {
            userHandle = Process.myUserHandle();
        }
        try {
            context2 = context;
            localBluetoothManager2 = localBluetoothManager;
            try {
                return new RouterInfoMediaManager(context2, str2, userHandle, localBluetoothManager2, mediaController);
            } catch (PackageNotAvailableException unused) {
                Log.w("InfoMediaManager", "Returning a no-op InfoMediaManager for package " + str2);
                return new NoOpInfoMediaManager(context2, str2, localBluetoothManager2, mediaController);
            }
        } catch (PackageNotAvailableException unused2) {
            context2 = context;
            localBluetoothManager2 = localBluetoothManager;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addMediaDeviceLocked(android.media.MediaRoute2Info r10, android.media.RoutingSessionInfo r11, android.media.RouteListingPreference.Item r12) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.InfoMediaManager.addMediaDeviceLocked(android.media.MediaRoute2Info, android.media.RoutingSessionInfo, android.media.RouteListingPreference$Item):void");
    }

    public abstract void deselectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo);

    public final void dispatchDeviceListAdded(List list) {
        MediaDevice mediaDeviceUpdateCurrentConnectedDevice;
        Log.i("InfoMediaManager", "dispatchDeviceListAdded()");
        if (DEBUG) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Log.d("InfoMediaManager", ((MediaDevice) it.next()).toString());
            }
        }
        for (LocalMediaManager.MediaDeviceCallback mediaDeviceCallback : (CopyOnWriteArraySet) this.mCallbacks) {
            ArrayList arrayList = new ArrayList(list);
            synchronized (mediaDeviceCallback.this$0.mMediaDevicesLock) {
                try {
                    mediaDeviceCallback.this$0.mMediaDevices.clear();
                    mediaDeviceCallback.this$0.mMediaDevices.addAll(arrayList);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        int i2 = ((MediaDevice) obj).mType;
                        if (i2 == 2 || i2 == 3 || i2 == 1) {
                            PackageManager packageManager = mediaDeviceCallback.this$0.mContext.getPackageManager();
                            if (packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback")) {
                                mediaDeviceCallback.this$0.mMediaDevices.addAll(mediaDeviceCallback.buildDisconnectedBluetoothDevice());
                            } else {
                                BluetoothMediaDevice mutingExpectedDevice = mediaDeviceCallback.getMutingExpectedDevice();
                                if (mutingExpectedDevice != null) {
                                    Log.d("LocalMediaManager", "Muting expected device added, id: " + mutingExpectedDevice.getId());
                                    mediaDeviceCallback.this$0.mMediaDevices.add(mutingExpectedDevice);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            InfoMediaManager infoMediaManager = mediaDeviceCallback.this$0.mInfoMediaManager;
            synchronized (infoMediaManager.mLock) {
                mediaDeviceUpdateCurrentConnectedDevice = infoMediaManager.mCurrentConnectedDevice;
            }
            LocalMediaManager localMediaManager = mediaDeviceCallback.this$0;
            if (mediaDeviceUpdateCurrentConnectedDevice == null) {
                mediaDeviceUpdateCurrentConnectedDevice = localMediaManager.updateCurrentConnectedDevice();
            }
            localMediaManager.mCurrentConnectedDevice = mediaDeviceUpdateCurrentConnectedDevice;
            LocalMediaManager localMediaManager2 = mediaDeviceCallback.this$0;
            ArrayList arrayList2 = new ArrayList(localMediaManager2.mMediaDevices);
            Iterator it2 = ((CopyOnWriteArrayList) localMediaManager2.getCallbacks()).iterator();
            while (it2.hasNext()) {
                ((LocalMediaManager.DeviceCallback) it2.next()).onDeviceListUpdate(arrayList2);
            }
            MediaDevice mediaDevice = mediaDeviceCallback.this$0.mOnTransferBluetoothDevice;
            if (mediaDevice != null && mediaDevice.isConnected()) {
                LocalMediaManager localMediaManager3 = mediaDeviceCallback.this$0;
                localMediaManager3.connectDevice(localMediaManager3.mOnTransferBluetoothDevice, new RoutingChangeInfo(4, false));
                LocalMediaManager localMediaManager4 = mediaDeviceCallback.this$0;
                InfoMediaManager infoMediaManager2 = localMediaManager4.mInfoMediaManager;
                MediaDevice mediaDevice2 = localMediaManager4.mOnTransferBluetoothDevice;
                infoMediaManager2.getClass();
                if (mediaDevice2.mState != 0) {
                    mediaDevice2.mState = 0;
                }
                LocalMediaManager localMediaManager5 = mediaDeviceCallback.this$0;
                MediaDevice mediaDevice3 = localMediaManager5.mOnTransferBluetoothDevice;
                Iterator it3 = ((CopyOnWriteArrayList) localMediaManager5.getCallbacks()).iterator();
                while (it3.hasNext()) {
                    ((LocalMediaManager.DeviceCallback) it3.next()).onSelectedDeviceStateChanged(mediaDevice3);
                }
                mediaDeviceCallback.this$0.mOnTransferBluetoothDevice = null;
            }
        }
    }

    public final MediaDevice findMediaDevice(String str) {
        Stream stream = getMediaDevices().stream();
        InfoMediaManager$$ExternalSyntheticLambda2 infoMediaManager$$ExternalSyntheticLambda2 = new InfoMediaManager$$ExternalSyntheticLambda2(0);
        infoMediaManager$$ExternalSyntheticLambda2.f$0 = str;
        VarHandle.storeStoreFence();
        return (MediaDevice) stream.filter(infoMediaManager$$ExternalSyntheticLambda2).findFirst().orElse(null);
    }

    public final RoutingSessionInfo getActiveRoutingSession() {
        List<RoutingSessionInfo> routingSessionsForPackage = getRoutingSessionsForPackage();
        RoutingSessionInfo routingSessionInfo = (RoutingSessionInfo) BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0.m(1, routingSessionsForPackage);
        MediaController mediaController = this.mMediaController;
        if (mediaController != null) {
            MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
            if (playbackInfo.getPlaybackType() == 1) {
                return (RoutingSessionInfo) routingSessionsForPackage.get(0);
            }
            String volumeControlId = playbackInfo.getVolumeControlId();
            for (RoutingSessionInfo routingSessionInfo2 : routingSessionsForPackage) {
                if (TextUtils.equals(volumeControlId, routingSessionInfo2.getId()) || (TextUtils.equals(volumeControlId, routingSessionInfo2.getOriginalId()) && TextUtils.equals(this.mMediaController.getPackageName(), routingSessionInfo2.getOwnerPackageName()))) {
                    return routingSessionInfo2;
                }
            }
        }
        return routingSessionInfo;
    }

    public final List getAvailableRoutes(RoutingSessionInfo routingSessionInfo) {
        ArrayList arrayList = new ArrayList();
        List selectedRoutes = getSelectedRoutes(routingSessionInfo);
        arrayList.addAll(selectedRoutes);
        arrayList.addAll(getSelectableRoutes(routingSessionInfo));
        for (MediaRoute2Info mediaRoute2Info : getTransferableRoutes()) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    arrayList.add(mediaRoute2Info);
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                if (TextUtils.equals(mediaRoute2Info.getId(), ((MediaRoute2Info) obj).getId())) {
                    break;
                }
            }
        }
        RouteListingPreference routeListingPreference = getRouteListingPreference();
        List listArrangeRouteListByPreference = arrayList;
        if (routeListingPreference != null) {
            listArrangeRouteListByPreference = Api34Impl.arrangeRouteListByPreference(selectedRoutes, getAvailableRoutesFromRouter(), routeListingPreference);
        }
        return Api34Impl.filterDuplicatedIds(listArrangeRouteListByPreference);
    }

    public abstract List getAvailableRoutesFromRouter();

    public abstract List getDeselectableRoutes(RoutingSessionInfo routingSessionInfo);

    public final List getMediaDevices() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mMediaDevices);
        }
        return arrayList;
    }

    public abstract RouteListingPreference getRouteListingPreference();

    public abstract List getRoutingSessionsForPackage();

    public abstract List getSelectableRoutes(RoutingSessionInfo routingSessionInfo);

    public abstract List getSelectedRoutes(RoutingSessionInfo routingSessionInfo);

    public final Map.Entry getSuggestionsWithPackage() {
        synchronized (this.mLock) {
            try {
                List list = (List) this.mSuggestedDeviceMap.get(this.mPackageName);
                if (list != null) {
                    return new AbstractMap.SimpleEntry(this.mPackageName, list);
                }
                if (this.mSuggestedDeviceMap.size() == 1) {
                    Map.Entry entry = (Map.Entry) ((HashMap) this.mSuggestedDeviceMap).entrySet().iterator().next();
                    if (entry.getValue() != null) {
                        return entry;
                    }
                }
                return new AbstractMap.SimpleEntry("", Collections.EMPTY_LIST);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract List getTransferableRoutes();

    public abstract List getTransferableRoutes(RoutingSessionInfo routingSessionInfo);

    public final void notifyDeviceSuggestionUpdated(String str, List list) {
        synchronized (this.mLock) {
            try {
                if (list == null) {
                    this.mSuggestedDeviceMap.remove(str);
                } else {
                    this.mSuggestedDeviceMap.put(str, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (updateMediaDevicesSuggestionState()) {
            dispatchDeviceListAdded(getMediaDevices());
        }
        Log.i("InfoMediaManager", "dispatchDeviceSuggestionsUpdated()");
        for (LocalMediaManager.MediaDeviceCallback mediaDeviceCallback : (CopyOnWriteArraySet) this.mCallbacks) {
            List list2 = (List) getSuggestionsWithPackage().getValue();
            Iterator it = ((CopyOnWriteArrayList) mediaDeviceCallback.this$0.getCallbacks()).iterator();
            while (it.hasNext()) {
                ((LocalMediaManager.DeviceCallback) it.next()).onDeviceSuggestionsUpdated(list2);
            }
        }
    }

    public final void rebuildDeviceList() {
        RouteListingPreference routeListingPreference = getRouteListingPreference();
        Map map = routeListingPreference != null ? (Map) routeListingPreference.getItems().stream().collect(Collectors.toMap(new InfoMediaManager$$ExternalSyntheticLambda0(0), new InfoMediaManager$$ExternalSyntheticLambda0(1))) : new HashMap();
        synchronized (this.mLock) {
            try {
                this.mMediaDevices.clear();
                RoutingSessionInfo activeRoutingSession = getActiveRoutingSession();
                for (MediaRoute2Info mediaRoute2Info : getAvailableRoutes(activeRoutingSession)) {
                    addMediaDeviceLocked(mediaRoute2Info, activeRoutingSession, (RouteListingPreference.Item) map.get(mediaRoute2Info.getId()));
                }
                if (!this.mMediaDevices.isEmpty()) {
                    this.mCurrentConnectedDevice = (MediaDevice) ((ArrayList) this.mMediaDevices).get(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        updateMediaDevicesSuggestionState();
    }

    public final void refreshDevices() {
        rebuildDeviceList();
        dispatchDeviceListAdded(getMediaDevices());
    }

    public abstract void registerRouter(ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0);

    public abstract void releaseSession(RoutingSessionInfo routingSessionInfo);

    public abstract void requestDeviceSuggestion();

    public abstract void selectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo);

    public abstract void setRouteVolume(MediaRoute2Info mediaRoute2Info, int i);

    public abstract void setSessionVolume(RoutingSessionInfo routingSessionInfo, int i);

    public abstract void startScanOnRouter();

    public abstract void stopScanOnRouter();

    public abstract void transferToRoute(MediaRoute2Info mediaRoute2Info, RoutingChangeInfo routingChangeInfo);

    public abstract void unregisterRouter();

    public final boolean updateMediaDevicesSuggestionState() {
        boolean z;
        HashSet hashSet = new HashSet();
        Map.Entry suggestionsWithPackage = getSuggestionsWithPackage();
        Iterator it = ((List) suggestionsWithPackage.getValue()).iterator();
        while (it.hasNext()) {
            hashSet.add(((SuggestedDeviceInfo) it.next()).getRouteId());
        }
        boolean zEquals = this.mPackageName.equals((String) suggestionsWithPackage.getKey());
        synchronized (this.mLock) {
            try {
                z = false;
                for (MediaDevice mediaDevice : this.mMediaDevices) {
                    boolean zIsSuggestedDevice = mediaDevice.isSuggestedDevice();
                    if (hashSet.contains(mediaDevice.getId())) {
                        mediaDevice.mIsSuggested = true;
                        mediaDevice.mIsSuggestedByApp = zEquals;
                    } else {
                        mediaDevice.mIsSuggested = false;
                        mediaDevice.mIsSuggestedByApp = false;
                    }
                    if (zIsSuggestedDevice != mediaDevice.isSuggestedDevice()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
