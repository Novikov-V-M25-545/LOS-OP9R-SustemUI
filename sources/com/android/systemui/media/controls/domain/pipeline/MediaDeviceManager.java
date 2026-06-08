package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaRouter2Manager;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.media.SuggestedDeviceManager;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.SuggestedDeviceManagerFactory;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManagerFactory;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager implements MediaDataManager.Listener {
    public static final MediaDeviceData EMPTY_AND_DISABLED_MEDIA_DEVICE_DATA = new MediaDeviceData(false, null, null, null, null, 24);
    public Executor bgExecutor;
    public ConfigurationController configurationController;
    public Context context;
    public MediaControllerFactory controllerFactory;
    public Map entries;
    public Executor fgExecutor;
    public Set listeners;
    public Lazy localBluetoothManager;
    public LocalMediaManagerFactory localMediaManagerFactory;
    public MediaDeviceLogger logger;
    public Lazy mr2manager;
    public MediaMuteAwaitConnectionManagerFactory muteAwaitConnectionManagerFactory;
    public SuggestedDeviceManagerFactory suggestedDeviceManagerFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Entry extends MediaController.Callback implements LocalMediaManager.DeviceCallback {
        public AboutToConnectDevice aboutToConnectDeviceOverride;
        public final MediaDeviceManager$Entry$configListener$1 configListener;
        public final MediaController controller;
        public MediaDeviceData current;
        public final boolean isResumption;
        public final String key;
        public final LocalMediaManager localMediaManager;
        public final MediaMuteAwaitConnectionManager muteAwaitConnectionManager;
        public final String oldKey;
        public int playbackType;
        public String playbackVolumeControlId;
        public final MediaDeviceManager$Entry$stop$1 requestSuggestionRunnable;
        public boolean started;
        public final SuggestedDeviceManager suggestedDeviceManager;
        public SuggestionData suggestionData;

        public Entry(String str, String str2, MediaController mediaController, LocalMediaManager localMediaManager, MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager, SuggestedDeviceManager suggestedDeviceManager, boolean z) {
            this.key = str;
            this.oldKey = str2;
            this.controller = mediaController;
            this.localMediaManager = localMediaManager;
            this.muteAwaitConnectionManager = mediaMuteAwaitConnectionManager;
            this.suggestedDeviceManager = suggestedDeviceManager;
            this.isResumption = z;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(1);
            mediaDeviceManager$Entry$stop$1.this$1 = MediaDeviceManager.this;
            mediaDeviceManager$Entry$stop$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.requestSuggestionRunnable = mediaDeviceManager$Entry$stop$1;
            MediaDeviceManager$Entry$configListener$1 mediaDeviceManager$Entry$configListener$1 = new MediaDeviceManager$Entry$configListener$1();
            mediaDeviceManager$Entry$configListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.configListener = mediaDeviceManager$Entry$configListener$1;
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public final void onAboutToConnectDeviceAdded(String str, String str2, Drawable drawable) {
            MediaDevice mediaDeviceById = this.localMediaManager.getMediaDeviceById(str);
            MediaDeviceData mediaDeviceData = new MediaDeviceData(true, drawable, str2, null, null, 24);
            AboutToConnectDevice aboutToConnectDevice = new AboutToConnectDevice();
            aboutToConnectDevice.fullMediaDevice = mediaDeviceById;
            aboutToConnectDevice.backupMediaDeviceData = mediaDeviceData;
            VarHandle.storeStoreFence();
            this.aboutToConnectDeviceOverride = aboutToConnectDevice;
            updateCurrent(true);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public final void onAboutToConnectDeviceRemoved() {
            this.aboutToConnectDeviceOverride = null;
            updateCurrent(true);
        }

        @Override // android.media.session.MediaController.Callback
        public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            int playbackType = playbackInfo.getPlaybackType();
            String volumeControlId = playbackInfo.getVolumeControlId();
            if (playbackType == this.playbackType && Intrinsics.areEqual(volumeControlId, this.playbackVolumeControlId)) {
                return;
            }
            this.playbackType = playbackType;
            this.playbackVolumeControlId = volumeControlId;
            updateCurrent(true);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public final void onDeviceListUpdate(List list) {
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(0);
            mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice) {
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(1);
            mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
        }

        public final void stop() {
            MediaDeviceManager mediaDeviceManager = MediaDeviceManager.this;
            Executor executor = mediaDeviceManager.bgExecutor;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(0);
            mediaDeviceManager$Entry$stop$1.this$0 = this;
            mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$stop$1);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0169  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void updateCurrent(boolean r20) {
            /*
                Method dump skipped, instruction units count: 533
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Entry.updateCurrent(boolean):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void updateSuggestion(com.android.settingslib.media.SuggestedDeviceState r10, boolean r11) {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Entry.updateSuggestion(com.android.settingslib.media.SuggestedDeviceState, boolean):void");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$onMediaDataRemoved$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaDeviceManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaDeviceManager mediaDeviceManager = this.this$0;
            String str = this.$key;
            boolean z = this.$userInitiated;
            Entry entry = (Entry) mediaDeviceManager.entries.remove(str);
            if (entry != null) {
                entry.stop();
            }
            Executor executor = mediaDeviceManager.fgExecutor;
            MediaDeviceManager$onMediaRemoved$1 mediaDeviceManager$onMediaRemoved$1 = new MediaDeviceManager$onMediaRemoved$1();
            mediaDeviceManager$onMediaRemoved$1.$token = entry;
            mediaDeviceManager$onMediaRemoved$1.this$0 = mediaDeviceManager;
            mediaDeviceManager$onMediaRemoved$1.$key = str;
            mediaDeviceManager$onMediaRemoved$1.$userInitiated = z;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$onMediaRemoved$1);
        }
    }

    public static final void access$processDevice(MediaDeviceManager mediaDeviceManager, String str, String str2, MediaDeviceData mediaDeviceData) {
        for (MediaDataCombineLatest mediaDataCombineLatest : mediaDeviceManager.listeners) {
            if (str2 != null) {
                mediaDataCombineLatest.getClass();
                if (!str2.equals(str) && mediaDataCombineLatest.entries.containsKey(str2)) {
                    Triple triple = (Triple) mediaDataCombineLatest.entries.remove(str2);
                    Pair pair = new Pair(triple != null ? (MediaData) triple.getFirst() : null, triple != null ? (SuggestionData) triple.getThird() : null);
                    mediaDataCombineLatest.entries.put(str, new Triple((MediaData) pair.component1(), mediaDeviceData, (SuggestionData) pair.component2()));
                    mediaDataCombineLatest.update(str, str2);
                }
            }
            Triple triple2 = (Triple) mediaDataCombineLatest.entries.get(str);
            Pair pair2 = new Pair(triple2 != null ? (MediaData) triple2.getFirst() : null, triple2 != null ? (SuggestionData) triple2.getThird() : null);
            mediaDataCombineLatest.entries.put(str, new Triple((MediaData) pair2.component1(), mediaDeviceData, (SuggestionData) pair2.component2()));
            mediaDataCombineLatest.update(str, str);
        }
    }

    public final void dump(PrintWriter printWriter) {
        MediaController.PlaybackInfo playbackInfo;
        MediaController.PlaybackInfo playbackInfo2;
        printWriter.println("MediaDeviceManager state:");
        for (Map.Entry entry : this.entries.entrySet()) {
            String str = (String) entry.getKey();
            Entry entry2 = (Entry) entry.getValue();
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "  key=", str);
            MediaController mediaController = entry2.controller;
            String volumeControlId = null;
            RoutingSessionInfo routingSessionForMediaController = mediaController != null ? ((MediaRouter2Manager) MediaDeviceManager.this.mr2manager.get()).getRoutingSessionForMediaController(mediaController) : null;
            List selectedRoutes = routingSessionForMediaController != null ? ((MediaRouter2Manager) MediaDeviceManager.this.mr2manager.get()).getSelectedRoutes(routingSessionForMediaController) : null;
            MediaDeviceData mediaDeviceData = entry2.current;
            printWriter.println("    current device is " + ((Object) (mediaDeviceData != null ? mediaDeviceData.name : null)));
            MediaController mediaController2 = entry2.controller;
            Integer numValueOf = (mediaController2 == null || (playbackInfo2 = mediaController2.getPlaybackInfo()) == null) ? null : Integer.valueOf(playbackInfo2.getPlaybackType());
            printWriter.println("    PlaybackType=" + numValueOf + " (1 for local, 2 for remote) cached=" + entry2.playbackType);
            MediaController mediaController3 = entry2.controller;
            if (mediaController3 != null && (playbackInfo = mediaController3.getPlaybackInfo()) != null) {
                volumeControlId = playbackInfo.getVolumeControlId();
            }
            printWriter.println("    volumeControlId=" + volumeControlId + " cached= " + entry2.playbackVolumeControlId);
            StringBuilder sb = new StringBuilder("    routingSession=");
            sb.append(routingSessionForMediaController);
            printWriter.println(sb.toString());
            printWriter.println("    selectedRoutes=" + selectedRoutes);
            printWriter.println("    currentConnectedDevice=" + entry2.localMediaManager.getCurrentConnectedDevice());
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        Executor executor = this.bgExecutor;
        MediaDeviceManager$onMediaLoaded$1 mediaDeviceManager$onMediaLoaded$1 = new MediaDeviceManager$onMediaLoaded$1(1);
        mediaDeviceManager$onMediaLoaded$1.this$0 = this;
        mediaDeviceManager$onMediaLoaded$1.$key = str;
        mediaDeviceManager$onMediaLoaded$1.$oldKey = str2;
        mediaDeviceManager$onMediaLoaded$1.$data = mediaData;
        VarHandle.storeStoreFence();
        executor.execute(mediaDeviceManager$onMediaLoaded$1);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        anonymousClass1.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
