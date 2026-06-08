package com.android.systemui.media.controls.domain.pipeline;

import android.graphics.drawable.Drawable;
import android.media.AudioDeviceAttributes;
import android.media.session.MediaController;
import com.android.settingslib.media.DeviceIconUtil;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.SuggestedDeviceManager;
import com.android.settingslib.media.SuggestedDeviceState;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Triple;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager$Entry$stop$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager.Entry this$0;
    public /* synthetic */ Object this$1;

    public /* synthetic */ MediaDeviceManager$Entry$stop$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        MediaController.PlaybackInfo playbackInfo;
        MediaController.PlaybackInfo playbackInfo2;
        int i = 2;
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.Entry entry = this.this$0;
                if (entry.started) {
                    entry.started = false;
                    MediaController mediaController = entry.controller;
                    if (mediaController != null) {
                        mediaController.unregisterCallback(entry);
                    }
                    MediaDeviceManager.Entry entry2 = this.this$0;
                    entry2.localMediaManager.unregisterCallback(entry2);
                    MediaDeviceManager.Entry entry3 = this.this$0;
                    SuggestedDeviceManager suggestedDeviceManager = entry3.suggestedDeviceManager;
                    synchronized (suggestedDeviceManager.lock) {
                        suggestedDeviceManager.listeners.remove(entry3);
                        zIsEmpty = suggestedDeviceManager.listeners.isEmpty();
                    }
                    if (zIsEmpty) {
                        suggestedDeviceManager.localMediaManager.unregisterCallback(suggestedDeviceManager.localMediaManagerDeviceCallback);
                    }
                    StandaloneCoroutine standaloneCoroutine = this.this$0.suggestedDeviceManager.suggestedDeviceConnectionManager.activeJob;
                    if (standaloneCoroutine != null) {
                        standaloneCoroutine.cancel(null);
                    }
                    MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager = this.this$0.muteAwaitConnectionManager;
                    mediaMuteAwaitConnectionManager.audioManager.unregisterMuteAwaitConnectionCallback(mediaMuteAwaitConnectionManager.muteAwaitConnectionChangeListener);
                    ((MediaDeviceManager) this.this$1).configurationController.removeCallback(this.this$0.configListener);
                    return;
                }
                return;
            case 1:
                Executor executor = ((MediaDeviceManager) this.this$1).bgExecutor;
                MediaDeviceManager.Entry entry4 = this.this$0;
                MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(i);
                mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = entry4;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
                return;
            case 2:
                MediaDeviceManager mediaDeviceManager = (MediaDeviceManager) this.this$1;
                MediaDeviceManager.Entry entry5 = this.this$0;
                String str = entry5.key;
                String str2 = entry5.oldKey;
                MediaDeviceData mediaDeviceData = entry5.current;
                SuggestionData suggestionData = entry5.suggestionData;
                for (MediaDataCombineLatest mediaDataCombineLatest : mediaDeviceManager.listeners) {
                    if (str2 != null) {
                        mediaDataCombineLatest.getClass();
                        if (!str2.equals(str) && mediaDataCombineLatest.entries.containsKey(str2)) {
                            Triple triple = (Triple) mediaDataCombineLatest.entries.remove(str2);
                            mediaDataCombineLatest.entries.put(str, new Triple(triple != null ? (MediaData) triple.getFirst() : null, mediaDeviceData, suggestionData));
                            mediaDataCombineLatest.update(str, str2);
                        }
                    }
                    Triple triple2 = (Triple) mediaDataCombineLatest.entries.get(str);
                    mediaDataCombineLatest.entries.put(str, new Triple(triple2 != null ? (MediaData) triple2.getFirst() : null, mediaDeviceData, suggestionData));
                    mediaDataCombineLatest.update(str, str);
                }
                return;
            case 3:
                MediaDeviceManager.Entry entry6 = this.this$0;
                if (entry6.started) {
                    return;
                }
                entry6.localMediaManager.registerCallback(entry6);
                MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager2 = this.this$0.muteAwaitConnectionManager;
                mediaMuteAwaitConnectionManager2.audioManager.registerMuteAwaitConnectionCallback(mediaMuteAwaitConnectionManager2.mainExecutor, mediaMuteAwaitConnectionManager2.muteAwaitConnectionChangeListener);
                AudioDeviceAttributes mutingExpectedDevice = mediaMuteAwaitConnectionManager2.audioManager.getMutingExpectedDevice();
                if (mutingExpectedDevice != null) {
                    mediaMuteAwaitConnectionManager2.currentMutedDevice = mutingExpectedDevice;
                    LocalMediaManager localMediaManager = mediaMuteAwaitConnectionManager2.localMediaManager;
                    String address = mutingExpectedDevice.getAddress();
                    String name = mutingExpectedDevice.getName();
                    DeviceIconUtil deviceIconUtil = mediaMuteAwaitConnectionManager2.deviceIconUtil;
                    Drawable drawable = deviceIconUtil.mContext.getDrawable(deviceIconUtil.getIconResIdFromMediaRouteType(DeviceIconUtil.AUDIO_DEVICE_TO_MEDIA_ROUTE_TYPE.get(mutingExpectedDevice.getType(), -1)));
                    Iterator it = ((CopyOnWriteArrayList) localMediaManager.getCallbacks()).iterator();
                    while (it.hasNext()) {
                        ((LocalMediaManager.DeviceCallback) it.next()).onAboutToConnectDeviceAdded(address, name, drawable);
                    }
                }
                MediaDeviceManager.Entry entry7 = this.this$0;
                MediaController mediaController2 = entry7.controller;
                entry7.playbackType = (mediaController2 == null || (playbackInfo2 = mediaController2.getPlaybackInfo()) == null) ? 0 : playbackInfo2.getPlaybackType();
                MediaDeviceManager.Entry entry8 = this.this$0;
                MediaController mediaController3 = entry8.controller;
                entry8.playbackVolumeControlId = (mediaController3 == null || (playbackInfo = mediaController3.getPlaybackInfo()) == null) ? null : playbackInfo.getVolumeControlId();
                MediaDeviceManager.Entry entry9 = this.this$0;
                MediaController mediaController4 = entry9.controller;
                if (mediaController4 != null) {
                    mediaController4.registerCallback(entry9);
                }
                this.this$0.updateCurrent(false);
                MediaDeviceManager.Entry entry10 = this.this$0;
                if (entry10.isResumption) {
                    entry10.updateSuggestion(null, false);
                } else {
                    SuggestedDeviceManager suggestedDeviceManager2 = entry10.suggestedDeviceManager;
                    synchronized (suggestedDeviceManager2.lock) {
                        zIsEmpty2 = suggestedDeviceManager2.listeners.isEmpty();
                        suggestedDeviceManager2.listeners.add(entry10);
                    }
                    if (zIsEmpty2) {
                        suggestedDeviceManager2.eagerlyUpdateState();
                        suggestedDeviceManager2.localMediaManager.registerCallback(suggestedDeviceManager2.localMediaManagerDeviceCallback);
                    }
                    MediaDeviceManager.Entry entry11 = this.this$0;
                    SuggestedDeviceManager suggestedDeviceManager3 = entry11.suggestedDeviceManager;
                    if (suggestedDeviceManager3.listeners.isEmpty()) {
                        suggestedDeviceManager3.eagerlyUpdateState();
                    }
                    entry11.updateSuggestion(suggestedDeviceManager3.suggestedDeviceState, false);
                }
                MediaDeviceManager mediaDeviceManager2 = (MediaDeviceManager) this.this$1;
                Executor executor2 = mediaDeviceManager2.fgExecutor;
                MediaDeviceManager.Entry entry12 = this.this$0;
                MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(i);
                mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager2;
                mediaDeviceManager$Entry$stop$1.this$0 = entry12;
                VarHandle.storeStoreFence();
                executor2.execute(mediaDeviceManager$Entry$stop$1);
                MediaDeviceManager.Entry entry13 = this.this$0;
                entry13.started = true;
                ((MediaDeviceManager) this.this$1).configurationController.addCallback(entry13.configListener);
                return;
            default:
                this.this$0.updateSuggestion((SuggestedDeviceState) this.this$1, true);
                return;
        }
    }
}
