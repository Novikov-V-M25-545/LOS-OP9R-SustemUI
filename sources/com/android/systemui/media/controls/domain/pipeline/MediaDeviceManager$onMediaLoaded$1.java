package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Handler;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.DeviceIconUtil;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.SuggestedDeviceConnectionManager;
import com.android.settingslib.media.SuggestedDeviceManager;
import com.android.settingslib.media.SuggestedDeviceManager$localMediaManagerDeviceCallback$1;
import com.android.settingslib.media.SuggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager.Entry;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
import com.android.systemui.media.controls.util.SuggestedDeviceManagerFactory;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManagerFactory;
import com.android.systemui.media.muteawait.MediaMuteAwaitLogger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager$onMediaLoaded$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ String $oldKey;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager this$0;

    public /* synthetic */ MediaDeviceManager$onMediaLoaded$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager$muteAwaitConnectionChangeListener$1] */
    @Override // java.lang.Runnable
    public final void run() {
        MediaDeviceManager.Entry entry;
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.access$processDevice(this.this$0, this.$key, this.$oldKey, this.$data.device);
                break;
            default:
                MediaDeviceManager mediaDeviceManager = this.this$0;
                String str = this.$key;
                String str2 = this.$oldKey;
                MediaData mediaData = this.$data;
                if (str2 != null && !str2.equals(str) && (entry = (MediaDeviceManager.Entry) mediaDeviceManager.entries.remove(str2)) != null) {
                    entry.stop();
                }
                MediaDeviceManager.Entry entry2 = (MediaDeviceManager.Entry) mediaDeviceManager.entries.get(str);
                if (entry2 != null) {
                    MediaController mediaController = entry2.controller;
                    if (Intrinsics.areEqual(mediaController != null ? mediaController.getSessionToken() : null, mediaData.token)) {
                    }
                }
                if (entry2 != null) {
                    entry2.stop();
                }
                int i = 0;
                if (mediaData.device == null) {
                    MediaSession.Token token = mediaData.token;
                    MediaController mediaControllerCreate = token != null ? mediaDeviceManager.controllerFactory.create(token) : null;
                    LocalMediaManagerFactory localMediaManagerFactory = mediaDeviceManager.localMediaManagerFactory;
                    String str3 = mediaData.packageName;
                    MediaSession.Token sessionToken = mediaControllerCreate != null ? mediaControllerCreate.getSessionToken() : null;
                    Context context = localMediaManagerFactory.context;
                    LocalBluetoothManager localBluetoothManager = localMediaManagerFactory.localBluetoothManager;
                    LocalMediaManager localMediaManager = new LocalMediaManager(localMediaManagerFactory.context, localBluetoothManager, InfoMediaManager.createInstance(context, str3, null, localBluetoothManager, sessionToken));
                    MediaMuteAwaitConnectionManagerFactory mediaMuteAwaitConnectionManagerFactory = mediaDeviceManager.muteAwaitConnectionManagerFactory;
                    Executor executor = mediaMuteAwaitConnectionManagerFactory.mainExecutor;
                    Context context2 = mediaMuteAwaitConnectionManagerFactory.context;
                    DeviceIconUtil deviceIconUtil = mediaMuteAwaitConnectionManagerFactory.deviceIconUtil;
                    MediaMuteAwaitLogger mediaMuteAwaitLogger = mediaMuteAwaitConnectionManagerFactory.logger;
                    final MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager = new MediaMuteAwaitConnectionManager();
                    mediaMuteAwaitConnectionManager.mainExecutor = executor;
                    mediaMuteAwaitConnectionManager.localMediaManager = localMediaManager;
                    mediaMuteAwaitConnectionManager.deviceIconUtil = deviceIconUtil;
                    mediaMuteAwaitConnectionManager.logger = mediaMuteAwaitLogger;
                    mediaMuteAwaitConnectionManager.audioManager = (AudioManager) context2.getSystemService("audio");
                    mediaMuteAwaitConnectionManager.muteAwaitConnectionChangeListener = new AudioManager.MuteAwaitConnectionCallback() { // from class: com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager$muteAwaitConnectionChangeListener$1
                        public final void onMutedUntilConnection(AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
                            MediaMuteAwaitLogger mediaMuteAwaitLogger2 = mediaMuteAwaitConnectionManager.logger;
                            String address = audioDeviceAttributes.getAddress();
                            String name = audioDeviceAttributes.getName();
                            boolean zContains = ArraysKt.contains(1, iArr);
                            LogBuffer logBuffer = mediaMuteAwaitLogger2.buffer;
                            LogMessage logMessageObtain = logBuffer.obtain("MediaMuteAwait", LogLevel.DEBUG, new MediaMuteAwaitLogger$$ExternalSyntheticLambda0(0), null);
                            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                            logMessageImpl.str1 = address;
                            logMessageImpl.str2 = name;
                            logMessageImpl.bool1 = zContains;
                            logBuffer.commit(logMessageObtain);
                            if (ArraysKt.contains(1, iArr)) {
                                MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager2 = mediaMuteAwaitConnectionManager;
                                mediaMuteAwaitConnectionManager2.currentMutedDevice = audioDeviceAttributes;
                                LocalMediaManager localMediaManager2 = mediaMuteAwaitConnectionManager2.localMediaManager;
                                String address2 = audioDeviceAttributes.getAddress();
                                String name2 = audioDeviceAttributes.getName();
                                DeviceIconUtil deviceIconUtil2 = mediaMuteAwaitConnectionManager.deviceIconUtil;
                                Drawable drawable = deviceIconUtil2.mContext.getDrawable(deviceIconUtil2.getIconResIdFromMediaRouteType(DeviceIconUtil.AUDIO_DEVICE_TO_MEDIA_ROUTE_TYPE.get(audioDeviceAttributes.getType(), -1)));
                                Iterator it = ((CopyOnWriteArrayList) localMediaManager2.getCallbacks()).iterator();
                                while (it.hasNext()) {
                                    ((LocalMediaManager.DeviceCallback) it.next()).onAboutToConnectDeviceAdded(address2, name2, drawable);
                                }
                            }
                        }

                        public final void onUnmutedEvent(int i2, AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
                            boolean zAreEqual = Intrinsics.areEqual(mediaMuteAwaitConnectionManager.currentMutedDevice, audioDeviceAttributes);
                            MediaMuteAwaitLogger mediaMuteAwaitLogger2 = mediaMuteAwaitConnectionManager.logger;
                            String address = audioDeviceAttributes.getAddress();
                            String name = audioDeviceAttributes.getName();
                            boolean zContains = ArraysKt.contains(1, iArr);
                            LogBuffer logBuffer = mediaMuteAwaitLogger2.buffer;
                            LogMessage logMessageObtain = logBuffer.obtain("MediaMuteAwait", LogLevel.DEBUG, new MediaMuteAwaitLogger$$ExternalSyntheticLambda0(1), null);
                            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                            logMessageImpl.str1 = address;
                            logMessageImpl.str2 = name;
                            logMessageImpl.bool1 = zContains;
                            logMessageImpl.bool2 = zAreEqual;
                            logBuffer.commit(logMessageObtain);
                            if (zAreEqual && ArraysKt.contains(1, iArr)) {
                                MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager2 = mediaMuteAwaitConnectionManager;
                                mediaMuteAwaitConnectionManager2.currentMutedDevice = null;
                                Iterator it = ((CopyOnWriteArrayList) mediaMuteAwaitConnectionManager2.localMediaManager.getCallbacks()).iterator();
                                while (it.hasNext()) {
                                    ((LocalMediaManager.DeviceCallback) it.next()).onAboutToConnectDeviceRemoved();
                                }
                            }
                        }
                    };
                    VarHandle.storeStoreFence();
                    SuggestedDeviceManagerFactory suggestedDeviceManagerFactory = mediaDeviceManager.suggestedDeviceManagerFactory;
                    CoroutineScope coroutineScope = suggestedDeviceManagerFactory.applicationScope;
                    SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = new SuggestedDeviceConnectionManager();
                    suggestedDeviceConnectionManager.localMediaManager = localMediaManager;
                    suggestedDeviceConnectionManager.coroutineScope = coroutineScope;
                    suggestedDeviceConnectionManager.isConnectInProgress = new AtomicBoolean(false);
                    VarHandle.storeStoreFence();
                    Handler handler = suggestedDeviceManagerFactory.handler;
                    SuggestedDeviceManager suggestedDeviceManager = new SuggestedDeviceManager();
                    suggestedDeviceManager.localMediaManager = localMediaManager;
                    suggestedDeviceManager.handler = handler;
                    suggestedDeviceManager.suggestedDeviceConnectionManager = suggestedDeviceConnectionManager;
                    suggestedDeviceManager.lock = new Object();
                    suggestedDeviceManager.listeners = new CopyOnWriteArraySet();
                    suggestedDeviceManager.mediaDevices = EmptyList.INSTANCE;
                    SuggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1 suggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1 = new SuggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1();
                    suggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1.this$0 = suggestedDeviceManager;
                    VarHandle.storeStoreFence();
                    suggestedDeviceManager.onSuggestedStateOverrideExpiredRunnable = suggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1;
                    SuggestedDeviceManager$localMediaManagerDeviceCallback$1 suggestedDeviceManager$localMediaManagerDeviceCallback$1 = new SuggestedDeviceManager$localMediaManagerDeviceCallback$1();
                    suggestedDeviceManager$localMediaManagerDeviceCallback$1.this$0 = suggestedDeviceManager;
                    VarHandle.storeStoreFence();
                    suggestedDeviceManager.localMediaManagerDeviceCallback = suggestedDeviceManager$localMediaManagerDeviceCallback$1;
                    VarHandle.storeStoreFence();
                    MediaDeviceManager.Entry entry3 = mediaDeviceManager.new Entry(str, str2, mediaControllerCreate, localMediaManager, mediaMuteAwaitConnectionManager, suggestedDeviceManager, mediaData.resumption);
                    mediaDeviceManager.entries.put(str, entry3);
                    Executor executor2 = mediaDeviceManager.bgExecutor;
                    MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(3);
                    mediaDeviceManager$Entry$stop$1.this$0 = entry3;
                    mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager;
                    VarHandle.storeStoreFence();
                    executor2.execute(mediaDeviceManager$Entry$stop$1);
                } else {
                    Executor executor3 = mediaDeviceManager.fgExecutor;
                    MediaDeviceManager$onMediaLoaded$1 mediaDeviceManager$onMediaLoaded$1 = new MediaDeviceManager$onMediaLoaded$1(i);
                    mediaDeviceManager$onMediaLoaded$1.this$0 = mediaDeviceManager;
                    mediaDeviceManager$onMediaLoaded$1.$key = str;
                    mediaDeviceManager$onMediaLoaded$1.$oldKey = str2;
                    mediaDeviceManager$onMediaLoaded$1.$data = mediaData;
                    VarHandle.storeStoreFence();
                    executor3.execute(mediaDeviceManager$onMediaLoaded$1);
                }
                break;
        }
    }
}
