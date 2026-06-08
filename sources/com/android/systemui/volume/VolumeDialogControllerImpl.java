package com.android.systemui.volume;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.media.AppId;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioSystem;
import android.media.IAudioService;
import android.media.IVolumeController;
import android.media.MediaMetadata;
import android.media.VolumePolicy;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.VibrationEffect;
import android.provider.Settings;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.lifecycle.Observer;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions;
import com.android.systemui.Dumpable;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.RingerModeLiveData;
import com.android.systemui.util.RingerModeTrackerImpl;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.wm.shell.R;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogControllerImpl implements VolumeDialogController, Dumpable {
    public static final ArrayMap STREAMS;
    public final ActivityManager mActivityManager;
    public final AudioManager mAudio;
    public final IAudioService mAudioService;
    public final AudioSharingInteractorImpl mAudioSharingInteractor;
    public final C mCallbacks;
    public final AtomicReference mCaptioningManager;
    public final Context mContext;
    public boolean mDeviceInteractive;
    public final boolean mHasVibrator;
    public boolean mInAudioSharing;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardManager mKeyguardManager;
    public long mLastToggledRingerOn;
    public final MediaSessions mMediaSessions;
    public final MediaSessionsCallbacks mMediaSessionsCallbacksW;
    public final NotificationManager mNoMan;
    public final PackageManager mPackageManager;
    public final RingerModeObservers mRingerModeObservers;
    public boolean mShowA11yStream;
    public boolean mShowSafetyWarning;
    public boolean mShowVolumeDialog;
    public final VolumeDialogController.State mState;
    public VolumeDialogComponent mUserActivityListener;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final VibratorHelper mVibrator;
    public final VC mVolumeController;
    public final VolumeControllerAdapter mVolumeControllerAdapter;
    public final VolumeLogger mVolumeLogger;
    public VolumePolicy mVolumePolicy;
    public final AnonymousClass1 mWakefullnessLifecycleObserver;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final W mWorker;
    public static final String TAG = Util.logTag(VolumeDialogControllerImpl.class);
    public static final AudioAttributes SONIFICIATION_VIBRATION_ATTRIBUTES = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();

    /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            this.this$0.mDeviceInteractive = false;
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            this.this$0.mDeviceInteractive = true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.mCaptioningManager.set((CaptioningManager) context.getSystemService(CaptioningManager.class));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C implements VolumeDialogController.Callbacks {
        public Map mCallbackMap;

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ boolean val$keyguardLocked;
            public /* synthetic */ int val$lockTaskModeState;
            public /* synthetic */ int val$reason;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowRequested(this.val$reason, this.val$keyguardLocked, this.val$lockTaskModeState);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$10, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass10 implements Runnable {
            public /* synthetic */ int val$csdWarning;
            public /* synthetic */ int val$durationMs;
            public /* synthetic */ Map.Entry val$entry;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowCsdWarning(this.val$csdWarning, this.val$durationMs);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$12, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass12 implements Runnable {
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ boolean val$show;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onAccessibilityModeChanged(Boolean.valueOf(this.val$show));
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Map.Entry val$entry;
            public /* synthetic */ int val$reason;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onDismissRequested(this.val$reason);
                        break;
                    case 1:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onLayoutDirectionChanged(this.val$reason);
                        break;
                    default:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowSafetyWarning(this.val$reason);
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements Runnable {
            public /* synthetic */ VolumeDialogController.State val$copy;
            public /* synthetic */ Map.Entry val$entry;

            @Override // java.lang.Runnable
            public final void run() {
                ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onStateChanged(this.val$copy);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$C$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass5 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Map.Entry val$entry;

            public /* synthetic */ AnonymousClass5(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onConfigurationChanged();
                        break;
                    case 1:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onVolumeChangedFromKey();
                        break;
                    case 2:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowVibrateHint();
                        break;
                    case 3:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onShowSilentHint();
                        break;
                    default:
                        ((VolumeDialogController.Callbacks) this.val$entry.getKey()).onScreenOff();
                        break;
                }
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onAccessibilityModeChanged(Boolean bool) {
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass12 anonymousClass12 = new AnonymousClass12();
                anonymousClass12.val$entry = entry;
                anonymousClass12.val$show = z;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass12);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionComponentStateChanged(Boolean bool, Boolean bool2) {
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0 volumeDialogControllerImpl$C$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0(1);
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$0 = entry;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$1 = z;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$2 = bool2;
                VarHandle.storeStoreFence();
                handler.post(volumeDialogControllerImpl$C$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
            boolean z = bool != null && bool.booleanValue();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0 volumeDialogControllerImpl$C$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0(0);
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$0 = entry;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$1 = z;
                volumeDialogControllerImpl$C$$ExternalSyntheticLambda0.f$2 = bool2;
                VarHandle.storeStoreFence();
                handler.post(volumeDialogControllerImpl$C$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onConfigurationChanged() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(0);
                anonymousClass5.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onDismissRequested(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onLayoutDirectionChanged(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onScreenOff() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(4);
                anonymousClass5.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowCsdWarning(int i, int i2) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass10 anonymousClass10 = new AnonymousClass10();
                anonymousClass10.val$entry = entry;
                anonymousClass10.val$csdWarning = i;
                anonymousClass10.val$durationMs = i2;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass10);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowRequested(int i, boolean z, int i2) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$entry = entry;
                anonymousClass1.val$reason = i;
                anonymousClass1.val$keyguardLocked = z;
                anonymousClass1.val$lockTaskModeState = i2;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSafetyWarning(int i) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
                anonymousClass2.val$entry = entry;
                anonymousClass2.val$reason = i;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowSilentHint() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(3);
                anonymousClass5.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onShowVibrateHint() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(2);
                anonymousClass5.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
            }
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onStateChanged(VolumeDialogController.State state) {
            System.currentTimeMillis();
            VolumeDialogController.State stateCopy = state.copy();
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.val$entry = entry;
                anonymousClass3.val$copy = stateCopy;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass3);
            }
            String str = Events.TAG;
        }

        @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
        public final void onVolumeChangedFromKey() {
            for (Map.Entry entry : ((ConcurrentHashMap) this.mCallbackMap).entrySet()) {
                Handler handler = (Handler) entry.getValue();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
                anonymousClass5.val$entry = entry;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass5);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaSessionsCallbacks {
        public int mNextStream;
        public HashMap mRemoteStreams;
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        public final void addStream(MediaSessions.SessionId sessionId, String str) {
            synchronized (this.mRemoteStreams) {
                try {
                    if (!this.mRemoteStreams.containsKey(sessionId)) {
                        this.mRemoteStreams.put(sessionId, Integer.valueOf(this.mNextStream));
                        Log.d(VolumeDialogControllerImpl.TAG, str + ": added stream " + this.mNextStream + " from token + " + sessionId.toString());
                        this.mNextStream = this.mNextStream + 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void onRemoteRemoved(MediaSessions.SessionId sessionId) {
            synchronized (this.mRemoteStreams) {
                try {
                    if (!this.mRemoteStreams.containsKey(sessionId)) {
                        Log.d(VolumeDialogControllerImpl.TAG, "onRemoteRemoved: stream doesn't exist, aborting remote removed for token:" + sessionId.toString());
                        return;
                    }
                    int iIntValue = ((Integer) this.mRemoteStreams.get(sessionId)).intValue();
                    this.this$0.mState.states.remove(iIntValue);
                    VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
                    if (volumeDialogControllerImpl.mState.activeStream == iIntValue) {
                        volumeDialogControllerImpl.updateActiveStreamW(-1);
                    }
                    VolumeDialogControllerImpl volumeDialogControllerImpl2 = this.this$0;
                    volumeDialogControllerImpl2.mCallbacks.onStateChanged(volumeDialogControllerImpl2.mState);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void onRemoteUpdate(MediaSessions.SessionId sessionId, String str, MediaSessions.VolumeInfo volumeInfo) {
            int iIntValue;
            addStream(sessionId, "onRemoteUpdate");
            synchronized (this.mRemoteStreams) {
                iIntValue = ((Integer) this.mRemoteStreams.get(sessionId)).intValue();
            }
            String str2 = VolumeDialogControllerImpl.TAG;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(iIntValue, "onRemoteUpdate: stream: ", " volume: ");
            sbM.append(volumeInfo.currentVolume);
            Slog.d(str2, sbM.toString());
            boolean z = true;
            boolean z2 = this.this$0.mState.states.indexOfKey(iIntValue) < 0;
            VolumeDialogController.StreamState streamStateStreamStateW = this.this$0.streamStateW(iIntValue);
            streamStateStreamStateW.dynamic = true;
            streamStateStreamStateW.levelMin = 0;
            streamStateStreamStateW.levelMax = volumeInfo.maxVolume;
            int i = streamStateStreamStateW.level;
            int i2 = volumeInfo.currentVolume;
            if (i != i2) {
                streamStateStreamStateW.level = i2;
                z2 = true;
            }
            if (Objects.equals(streamStateStreamStateW.remoteLabel, str)) {
                z = z2;
            } else {
                streamStateStreamStateW.name = -1;
                streamStateStreamStateW.remoteLabel = str;
            }
            if (z) {
                StringBuilder sbM2 = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("onRemoteUpdate: ", str, ": ");
                sbM2.append(streamStateStreamStateW.level);
                sbM2.append(" of ");
                BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(sbM2, streamStateStreamStateW.levelMax, str2);
                VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
                volumeDialogControllerImpl.mCallbacks.onStateChanged(volumeDialogControllerImpl.mState);
            }
        }

        public final void onRemoteVolumeChanged(MediaSessions.SessionId sessionId, int i) {
            int iIntValue;
            addStream(sessionId, "onRemoteVolumeChanged");
            synchronized (this.mRemoteStreams) {
                iIntValue = ((Integer) this.mRemoteStreams.get(sessionId)).intValue();
            }
            boolean zShouldShowUI = this.this$0.shouldShowUI(i);
            String str = VolumeDialogControllerImpl.TAG;
            Slog.d(str, "onRemoteVolumeChanged: stream: " + iIntValue + " showui? " + zShouldShowUI);
            boolean zUpdateActiveStreamW = this.this$0.updateActiveStreamW(iIntValue);
            if (zShouldShowUI) {
                zUpdateActiveStreamW |= this.this$0.checkRoutedToBluetoothW(3);
            }
            if (zUpdateActiveStreamW) {
                Slog.d(str, "onRemoteChanged: updatingState");
                VolumeDialogControllerImpl volumeDialogControllerImpl = this.this$0;
                volumeDialogControllerImpl.mCallbacks.onStateChanged(volumeDialogControllerImpl.mState);
            }
            if (zShouldShowUI) {
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = this.this$0;
                volumeDialogControllerImpl2.mCallbacks.onShowRequested(2, volumeDialogControllerImpl2.mKeyguardManager.isKeyguardLocked(), volumeDialogControllerImpl2.mActivityManager.getLockTaskModeState());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            boolean zUpdateEffectsSuppressorW = false;
            if (action.equals("android.media.VOLUME_CHANGED_ACTION")) {
                int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                int intExtra2 = intent.getIntExtra("android.media.EXTRA_PREV_VOLUME_STREAM_VALUE", -1);
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive VOLUME_CHANGED_ACTION stream=" + intExtra + " oldLevel=" + intExtra2);
                }
                if (intExtra != -1) {
                    zUpdateEffectsSuppressorW = VolumeDialogControllerImpl.this.onVolumeChangedW(intExtra, 0, false);
                }
            } else if (action.equals("android.media.STREAM_DEVICES_CHANGED_ACTION")) {
                int intExtra3 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                int intExtra4 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_DEVICES", -1);
                int intExtra5 = intent.getIntExtra("android.media.EXTRA_PREV_VOLUME_STREAM_DEVICES", -1);
                if (D.BUG) {
                    BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(intExtra3, intExtra4, "onReceive STREAM_DEVICES_CHANGED_ACTION stream=", " devices=", " oldDevices="), intExtra5, VolumeDialogControllerImpl.TAG);
                }
                if (intExtra3 != -1) {
                    zUpdateEffectsSuppressorW = VolumeDialogControllerImpl.this.checkRoutedToBluetoothW(intExtra3) | VolumeDialogControllerImpl.this.onVolumeChangedW(intExtra3, 0, false);
                }
            } else if (action.equals("android.media.STREAM_MUTE_CHANGED_ACTION")) {
                int intExtra6 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                boolean booleanExtra = intent.getBooleanExtra("android.media.EXTRA_STREAM_VOLUME_MUTED", false);
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive STREAM_MUTE_CHANGED_ACTION stream=" + intExtra6 + " muted=" + booleanExtra);
                }
                if (intExtra6 != -1) {
                    zUpdateEffectsSuppressorW = VolumeDialogControllerImpl.this.updateStreamMuteW(intExtra6, booleanExtra);
                }
            } else if (action.equals("android.os.action.ACTION_EFFECTS_SUPPRESSOR_CHANGED")) {
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive ACTION_EFFECTS_SUPPRESSOR_CHANGED");
                }
                VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
                zUpdateEffectsSuppressorW = volumeDialogControllerImpl.updateEffectsSuppressorW(volumeDialogControllerImpl.mNoMan.getEffectsSuppressor());
            } else if (action.equals("android.intent.action.CONFIGURATION_CHANGED")) {
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive ACTION_CONFIGURATION_CHANGED");
                }
                VolumeDialogControllerImpl.this.mCallbacks.onConfigurationChanged();
            } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive ACTION_SCREEN_OFF");
                }
                VolumeDialogControllerImpl.this.mCallbacks.onScreenOff();
            } else if (action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                if (D.BUG) {
                    Log.d(VolumeDialogControllerImpl.TAG, "onReceive ACTION_CLOSE_SYSTEM_DIALOGS");
                }
                VolumeDialogControllerImpl.this.mCallbacks.onDismissRequested(2);
            }
            if (zUpdateEffectsSuppressorW) {
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = VolumeDialogControllerImpl.this;
                volumeDialogControllerImpl2.mCallbacks.onStateChanged(volumeDialogControllerImpl2.mState);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RingerModeObservers {
        public RingerModeLiveData mRingerMode;
        public RingerModeLiveData mRingerModeInternal;
        public AnonymousClass1 mRingerModeInternalObserver;
        public AnonymousClass1 mRingerModeObserver;
        public /* synthetic */ VolumeDialogControllerImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.VolumeDialogControllerImpl$RingerModeObservers$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Observer {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ RingerModeObservers this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        W w = this.this$1.this$0.mWorker;
                        VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(0);
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0.f$0 = this;
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0.f$1 = (Integer) obj;
                        VarHandle.storeStoreFence();
                        w.post(volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0);
                        break;
                    default:
                        W w2 = this.this$1.this$0.mWorker;
                        VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02 = new VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(1);
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02.f$0 = this;
                        volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02.f$1 = (Integer) obj;
                        VarHandle.storeStoreFence();
                        w2.post(volumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda02);
                        break;
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingObserver extends ContentObserver {
        public final Uri ZEN_MODE_CONFIG_URI;
        public final Uri ZEN_MODE_URI;

        public SettingObserver(W w) {
            super(w);
            this.ZEN_MODE_URI = Settings.Global.getUriFor("zen_mode");
            this.ZEN_MODE_CONFIG_URI = Settings.Global.getUriFor("zen_mode_config_etag");
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            boolean zUpdateZenModeW = this.ZEN_MODE_URI.equals(uri) ? VolumeDialogControllerImpl.this.updateZenModeW() : false;
            if (this.ZEN_MODE_CONFIG_URI.equals(uri)) {
                zUpdateZenModeW |= VolumeDialogControllerImpl.this.updateZenConfig();
            }
            if (zUpdateZenModeW) {
                VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
                volumeDialogControllerImpl.mCallbacks.onStateChanged(volumeDialogControllerImpl.mState);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VC extends IVolumeController.Stub {
        public final String TAG = MediaType$$ExternalSyntheticOutline0.m(new StringBuilder(), VolumeDialogControllerImpl.TAG, ".VC");

        public VC() {
        }

        public final void dismiss() {
            if (D.BUG) {
                Log.d(this.TAG, "dismiss requested");
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(2, 2, 0).sendToTarget();
            VolumeDialogControllerImpl.this.mWorker.sendEmptyMessage(2);
        }

        public final void displayCsdWarning(int i, int i2) {
            if (D.BUG) {
                ExifInterface$$ExternalSyntheticOutline0.m(i2, "displayCsdWarning durMs=", this.TAG);
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(16, i, i2).sendToTarget();
        }

        public final void displaySafeVolumeWarning(int i) {
            if (D.BUG) {
                Log.d(this.TAG, "displaySafeVolumeWarning ".concat(com.android.settingslib.volume.Util.audioManagerFlagsToString(i)));
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(13, i, 0).sendToTarget();
        }

        public final void masterMuteChanged(int i) {
            if (D.BUG) {
                Log.d(this.TAG, "masterMuteChanged");
            }
        }

        public final void setA11yMode(int i) {
            if (D.BUG) {
                ExifInterface$$ExternalSyntheticOutline0.m(i, "setA11yMode to ", this.TAG);
            }
            if (i == 0) {
                VolumeDialogControllerImpl.this.mShowA11yStream = false;
            } else if (i != 1) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Invalid accessibility mode ", this.TAG);
            } else {
                VolumeDialogControllerImpl.this.mShowA11yStream = true;
            }
            VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
            volumeDialogControllerImpl.mWorker.obtainMessage(14, Boolean.valueOf(volumeDialogControllerImpl.mShowA11yStream)).sendToTarget();
        }

        public final void setLayoutDirection(int i) {
            if (D.BUG) {
                Log.d(this.TAG, "setLayoutDirection");
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(8, i, 0).sendToTarget();
        }

        public final void volumeChanged(int i, int i2) {
            if (D.BUG) {
                Log.d(this.TAG, "volumeChanged " + AudioSystem.streamToString(i) + " " + com.android.settingslib.volume.Util.audioManagerFlagsToString(i2));
            }
            VolumeDialogControllerImpl.this.mWorker.obtainMessage(1, i, i2).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class W extends Handler {
        public W(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            VolumeDialogControllerImpl volumeDialogControllerImpl = VolumeDialogControllerImpl.this;
            VolumeDialogController.State state = volumeDialogControllerImpl.mState;
            C c = volumeDialogControllerImpl.mCallbacks;
            switch (message.what) {
                case 1:
                    volumeDialogControllerImpl.onVolumeChangedW(message.arg1, message.arg2, true);
                    break;
                case 2:
                    c.onDismissRequested(message.arg1);
                    break;
                case 3:
                    for (Integer num : VolumeDialogControllerImpl.STREAMS.keySet()) {
                        int iIntValue = num.intValue();
                        volumeDialogControllerImpl.updateStreamLevelW(iIntValue, volumeDialogControllerImpl.mAudio.getLastAudibleStreamVolume(iIntValue));
                        volumeDialogControllerImpl.streamStateW(iIntValue).levelMin = volumeDialogControllerImpl.mAudio.getStreamMinVolumeInt(iIntValue);
                        volumeDialogControllerImpl.streamStateW(iIntValue).levelMax = Math.max(1, volumeDialogControllerImpl.mAudio.getStreamMaxVolume(iIntValue));
                        volumeDialogControllerImpl.updateStreamMuteW(iIntValue, volumeDialogControllerImpl.mAudio.isStreamMute(iIntValue));
                        VolumeDialogController.StreamState streamStateStreamStateW = volumeDialogControllerImpl.streamStateW(iIntValue);
                        streamStateStreamStateW.muteSupported = volumeDialogControllerImpl.mAudio.isStreamMutableByUi(iIntValue);
                        streamStateStreamStateW.name = ((Integer) VolumeDialogControllerImpl.STREAMS.get(num)).intValue();
                        volumeDialogControllerImpl.checkRoutedToBluetoothW(iIntValue);
                    }
                    Integer value = volumeDialogControllerImpl.mRingerModeObservers.mRingerMode.getValue();
                    int iIntValue2 = value.intValue();
                    if (iIntValue2 != state.ringerModeExternal) {
                        state.ringerModeExternal = iIntValue2;
                        Events.writeEvent(12, value);
                    }
                    volumeDialogControllerImpl.updateZenModeW();
                    volumeDialogControllerImpl.updateZenConfig();
                    volumeDialogControllerImpl.updateEffectsSuppressorW(volumeDialogControllerImpl.mNoMan.getEffectsSuppressor());
                    c.onStateChanged(state);
                    break;
                case 4:
                    int i = message.arg1;
                    if (message.arg2 != 0) {
                        volumeDialogControllerImpl.mAudio.setRingerMode(i);
                    } else {
                        volumeDialogControllerImpl.mAudio.setRingerModeInternal(i);
                    }
                    break;
                case 5:
                    int i2 = message.arg1;
                    String str = VolumeDialogControllerImpl.TAG;
                    if (D.BUG) {
                        ExifInterface$$ExternalSyntheticOutline0.m(i2, "onSetZenModeW ", str);
                    }
                    volumeDialogControllerImpl.mNoMan.setZenMode(i2, null, str);
                    break;
                case 6:
                    Condition condition = (Condition) message.obj;
                    volumeDialogControllerImpl.mNoMan.setZenMode(state.zenMode, condition != null ? condition.id : null, VolumeDialogControllerImpl.TAG);
                    break;
                case 7:
                    volumeDialogControllerImpl.mAudio.adjustStreamVolume(message.arg1, message.arg2 != 0 ? -100 : 100, 0);
                    break;
                case 8:
                    c.onLayoutDirectionChanged(message.arg1);
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    c.onConfigurationChanged();
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    volumeDialogControllerImpl.onSetStreamVolumeW(message.arg1, message.arg2);
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    if (volumeDialogControllerImpl.updateActiveStreamW(message.arg1)) {
                        c.onStateChanged(state);
                    }
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    boolean z = message.arg1 != 0;
                    VolumeControllerAdapter volumeControllerAdapter = volumeDialogControllerImpl.mVolumeControllerAdapter;
                    CoroutineTracingKt.launchTraced$default(volumeControllerAdapter.coroutineScope, null, null, null, new VolumeControllerAdapter$notifyVolumeControllerVisible$1(volumeControllerAdapter, z, null), 7);
                    if (!z && volumeDialogControllerImpl.updateActiveStreamW(-1)) {
                        c.onStateChanged(state);
                        break;
                    }
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    int i3 = message.arg1;
                    if (volumeDialogControllerImpl.mShowSafetyWarning) {
                        c.onShowSafetyWarning(i3);
                    }
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    c.onAccessibilityModeChanged((Boolean) message.obj);
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    Boolean bool = (Boolean) message.obj;
                    bool.getClass();
                    CaptioningManager captioningManager = (CaptioningManager) volumeDialogControllerImpl.mCaptioningManager.get();
                    if (captioningManager != null) {
                        c.onCaptionComponentStateChanged(Boolean.valueOf(captioningManager.isSystemAudioCaptioningUiEnabled()), bool);
                    } else {
                        Log.e(VolumeDialogControllerImpl.TAG, "onGetCaptionsComponentStateW(), null captioningManager");
                    }
                    break;
                case 16:
                    c.onShowCsdWarning(message.arg1, message.arg2);
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    Boolean bool2 = (Boolean) message.obj;
                    bool2.getClass();
                    CaptioningManager captioningManager2 = (CaptioningManager) volumeDialogControllerImpl.mCaptioningManager.get();
                    if (captioningManager2 != null) {
                        c.onCaptionEnabledStateChanged(Boolean.valueOf(captioningManager2.isSystemAudioCaptioningEnabled()), bool2);
                    } else {
                        Log.e(VolumeDialogControllerImpl.TAG, "onGetCaptionsEnabledStateW(), null captioningManager");
                    }
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                    CaptioningManager captioningManager3 = (CaptioningManager) volumeDialogControllerImpl.mCaptioningManager.get();
                    if (captioningManager3 != null) {
                        captioningManager3.setSystemAudioCaptioningEnabled(zBooleanValue);
                        c.onCaptionEnabledStateChanged(Boolean.valueOf(captioningManager3.isSystemAudioCaptioningEnabled()), Boolean.FALSE);
                    } else {
                        Log.e(VolumeDialogControllerImpl.TAG, "onGetCaptionsEnabledStateW(), null captioningManager");
                    }
                    break;
            }
        }
    }

    static {
        ArrayMap arrayMap = new ArrayMap();
        STREAMS = arrayMap;
        arrayMap.put(4, Integer.valueOf(R.string.stream_alarm));
        arrayMap.put(8, Integer.valueOf(R.string.stream_dtmf));
        arrayMap.put(3, Integer.valueOf(R.string.stream_music));
        arrayMap.put(10, Integer.valueOf(R.string.stream_accessibility));
        arrayMap.put(5, Integer.valueOf(R.string.stream_notification));
        arrayMap.put(2, Integer.valueOf(R.string.stream_ring));
        arrayMap.put(1, Integer.valueOf(R.string.stream_system));
        arrayMap.put(7, Integer.valueOf(R.string.stream_system_enforced));
        arrayMap.put(9, Integer.valueOf(R.string.stream_tts));
        arrayMap.put(0, Integer.valueOf(R.string.stream_voice_call));
        arrayMap.put(11, Integer.valueOf(R.string.stream_assistant));
    }

    public VolumeDialogControllerImpl(Context context, BroadcastDispatcher broadcastDispatcher, RingerModeTrackerImpl ringerModeTrackerImpl, ThreadFactoryImpl threadFactoryImpl, AudioManager audioManager, NotificationManager notificationManager, VibratorHelper vibratorHelper, IAudioService iAudioService, VolumeControllerAdapter volumeControllerAdapter, AccessibilityManager accessibilityManager, PackageManager packageManager, WakefulnessLifecycle wakefulnessLifecycle, KeyguardManager keyguardManager, ActivityManager activityManager, UserTracker userTracker, DumpManager dumpManager, AudioSharingInteractorImpl audioSharingInteractorImpl, JavaAdapter javaAdapter, VolumeLogger volumeLogger) {
        BroadcastReceiver receiver = new Receiver();
        AtomicReference atomicReference = new AtomicReference();
        this.mCaptioningManager = atomicReference;
        C c = new C();
        c.mCallbackMap = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        this.mCallbacks = c;
        VolumeDialogController.State state = new VolumeDialogController.State();
        this.mState = state;
        this.mDeviceInteractive = true;
        this.mInAudioSharing = false;
        VC vc = new VC();
        this.mVolumeController = vc;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefullnessLifecycleObserver = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mPackageManager = packageManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        Events.writeEvent(5, new Object[0]);
        HandlerThread handlerThread = new HandlerThread("VolumeDialogControllerImpl");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        W w = new W(looper);
        this.mWorker = w;
        MediaSessionsCallbacks mediaSessionsCallbacks = new MediaSessionsCallbacks();
        mediaSessionsCallbacks.this$0 = this;
        mediaSessionsCallbacks.mRemoteStreams = new HashMap();
        mediaSessionsCallbacks.mNextStream = 100;
        VarHandle.storeStoreFence();
        this.mMediaSessionsCallbacksW = mediaSessionsCallbacks;
        this.mMediaSessions = new MediaSessions(applicationContext, looper, mediaSessionsCallbacks);
        this.mAudioSharingInteractor = audioSharingInteractorImpl;
        this.mJavaAdapter = javaAdapter;
        this.mVolumeLogger = volumeLogger;
        this.mAudio = audioManager;
        this.mNoMan = notificationManager;
        SettingObserver settingObserver = new SettingObserver(w);
        RingerModeLiveData ringerModeLiveData = ringerModeTrackerImpl.ringerMode;
        RingerModeLiveData ringerModeLiveData2 = ringerModeTrackerImpl.ringerModeInternal;
        RingerModeObservers ringerModeObservers = new RingerModeObservers();
        ringerModeObservers.this$0 = this;
        RingerModeObservers.AnonymousClass1 anonymousClass12 = new RingerModeObservers.AnonymousClass1(0);
        anonymousClass12.this$1 = ringerModeObservers;
        VarHandle.storeStoreFence();
        ringerModeObservers.mRingerModeObserver = anonymousClass12;
        RingerModeObservers.AnonymousClass1 anonymousClass13 = new RingerModeObservers.AnonymousClass1(1);
        anonymousClass13.this$1 = ringerModeObservers;
        VarHandle.storeStoreFence();
        ringerModeObservers.mRingerModeInternalObserver = anonymousClass13;
        ringerModeObservers.mRingerMode = ringerModeLiveData;
        ringerModeObservers.mRingerModeInternal = ringerModeLiveData2;
        VarHandle.storeStoreFence();
        this.mRingerModeObservers = ringerModeObservers;
        int iIntValue = ringerModeLiveData.getValue().intValue();
        if (iIntValue != -1) {
            state.ringerModeExternal = iIntValue;
        }
        ringerModeLiveData.observeForever(anonymousClass12);
        int iIntValue2 = ringerModeLiveData2.getValue().intValue();
        if (iIntValue2 != -1) {
            state.ringerModeInternal = iIntValue2;
        }
        ringerModeLiveData2.observeForever(anonymousClass13);
        applicationContext.getContentResolver().registerContentObserver(settingObserver.ZEN_MODE_URI, false, settingObserver);
        applicationContext.getContentResolver().registerContentObserver(settingObserver.ZEN_MODE_CONFIG_URI, false, settingObserver);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        intentFilter.addAction("android.media.STREAM_DEVICES_CHANGED_ACTION");
        intentFilter.addAction("android.media.STREAM_MUTE_CHANGED_ACTION");
        intentFilter.addAction("android.os.action.ACTION_EFFECTS_SUPPRESSOR_CHANGED");
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        broadcastDispatcher.registerReceiverWithHandler(receiver, intentFilter, w);
        this.mVibrator = vibratorHelper;
        this.mHasVibrator = vibratorHelper.hasVibrator();
        this.mAudioService = iAudioService;
        this.mVolumeControllerAdapter = volumeControllerAdapter;
        this.mKeyguardManager = keyguardManager;
        this.mActivityManager = activityManager;
        this.mUserTracker = userTracker;
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        userTrackerImpl.addCallback(anonymousClass2, new HandlerExecutor(w));
        atomicReference.set((CaptioningManager) userTrackerImpl.getUserContext().getSystemService(CaptioningManager.class));
        dumpManager.registerDumpable("VolumeDialogControllerImpl", this);
        vc.setA11yMode(accessibilityManager.isAccessibilityVolumeStreamActive() ? 1 : 0);
        wakefulnessLifecycle.mObservers.add(anonymousClass1);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void addCallback(VolumeDialogController.Callbacks callbacks, Handler handler) {
        C c = this.mCallbacks;
        c.getClass();
        if (callbacks == null || handler == null) {
            throw new IllegalArgumentException();
        }
        c.mCallbackMap.put(callbacks, handler);
        callbacks.onAccessibilityModeChanged(Boolean.valueOf(this.mShowA11yStream));
    }

    public final boolean checkRoutedToBluetoothW(int i) {
        if (i != 3) {
            if (i == 0) {
                return updateStreamRoutedToBluetoothW(i, (this.mAudio.getDevicesForStream(0) & 536871008) != 0);
            }
            return false;
        }
        if (!this.mInAudioSharing && (this.mAudio.getDevicesForStream(3) & 536871808) == 0) {
            z = false;
        }
        return updateStreamRoutedToBluetoothW(i, z);
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("VolumeDialogControllerImpl state:");
        printWriter.print("  mVolumePolicy: ");
        printWriter.println(this.mVolumePolicy);
        printWriter.print("  mState: ");
        printWriter.println(this.mState.toString(4));
        printWriter.print("  mHasVibrator: ");
        printWriter.println(this.mHasVibrator);
        synchronized (this.mMediaSessionsCallbacksW.mRemoteStreams) {
            printWriter.print("  mRemoteStreams: ");
            printWriter.println(this.mMediaSessionsCallbacksW.mRemoteStreams.values());
        }
        printWriter.print("  mShowA11yStream: ");
        printWriter.println(this.mShowA11yStream);
        printWriter.println();
        MediaSessions mediaSessions = this.mMediaSessions;
        mediaSessions.getClass();
        printWriter.println("MediaSessions state:");
        printWriter.print("  mInit: ");
        printWriter.println(mediaSessions.mInit);
        printWriter.print("  mRecords.size: ");
        printWriter.println(mediaSessions.mRecords.size());
        Iterator it = mediaSessions.mRecords.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            MediaController mediaController = ((MediaSessions.MediaControllerRecord) it.next()).controller;
            printWriter.println("  Controller " + i + ": " + mediaController.getPackageName());
            String strPlaybackStateToString = com.android.settingslib.volume.Util.playbackStateToString(mediaController.getPlaybackState());
            StringBuilder sb = new StringBuilder("    PlaybackState: ");
            sb.append(strPlaybackStateToString);
            printWriter.println(sb.toString());
            printWriter.println("    PlaybackInfo: " + com.android.settingslib.volume.Util.playbackInfoToString(mediaController.getPlaybackInfo()));
            MediaMetadata metadata = mediaController.getMetadata();
            if (metadata != null) {
                printWriter.println("  MediaMetadata.desc=" + metadata.getDescription());
            }
            printWriter.println("    RatingType: " + mediaController.getRatingType());
            printWriter.println("    Flags: " + mediaController.getFlags());
            printWriter.println("    Extras:");
            Bundle extras = mediaController.getExtras();
            if (extras == null) {
                printWriter.println("      <null>");
            } else {
                for (String str : extras.keySet()) {
                    printWriter.println("      " + str + "=" + extras.get(str));
                }
            }
            printWriter.println("    QueueTitle: " + ((Object) mediaController.getQueueTitle()));
            List<MediaSession.QueueItem> queue = mediaController.getQueue();
            if (queue != null && !queue.isEmpty()) {
                printWriter.println("    Queue:");
                Iterator<MediaSession.QueueItem> it2 = queue.iterator();
                while (it2.hasNext()) {
                    printWriter.println("      " + it2.next());
                }
            }
            printWriter.println("    sessionActivity: " + mediaController.getSessionActivity());
        }
    }

    public final void forceVolumeControlStreamW(int i, boolean z) {
        if (i >= (z ? 99 : 100)) {
            i = -1;
        }
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline0.m(i, "forceVolumeControlStream ", TAG);
        }
        VolumeDialogControllerImpl$$ExternalSyntheticLambda5 volumeDialogControllerImpl$$ExternalSyntheticLambda5 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda5();
        volumeDialogControllerImpl$$ExternalSyntheticLambda5.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        this.mWorker.post(volumeDialogControllerImpl$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final AudioManager getAudioManager() {
        return this.mAudio;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void getCaptionsComponentState(boolean z) {
        this.mWorker.obtainMessage(15, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void getCaptionsEnabledState(boolean z) {
        this.mWorker.obtainMessage(17, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void getState() {
        this.mWorker.sendEmptyMessage(3);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final boolean hasVibrator() {
        return this.mHasVibrator;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void notifyVisible(boolean z) {
        this.mWorker.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }

    public final void onSetStreamVolumeW(int i, int i2) {
        MediaSessions.SessionId sessionId;
        MediaSessions.ProxyMediaRouter2Record proxyMediaRouter2Record;
        if (D.BUG) {
            Log.d(TAG, "onSetStreamVolumeW " + i + " level=" + i2);
        }
        int i3 = 0;
        if (i == 99) {
            VolumeDialogControllerImpl$$ExternalSyntheticLambda3 volumeDialogControllerImpl$$ExternalSyntheticLambda3 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda3(i3);
            volumeDialogControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapter javaAdapter = this.mJavaAdapter;
            AudioSharingInteractorImpl audioSharingInteractorImpl = this.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractorImpl);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda1 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1();
            volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$0 = audioSharingInteractorImpl;
            VarHandle.storeStoreFence();
            Context context = this.mContext;
            VolumeDialogControllerImpl$$ExternalSyntheticLambda0 volumeDialogControllerImpl$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda0(2);
            volumeDialogControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            volumeDialogControllerImpl$$ExternalSyntheticLambda0.f$1 = i2;
            VarHandle.storeStoreFence();
            javaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda1, context, volumeDialogControllerImpl$$ExternalSyntheticLambda0, volumeDialogControllerImpl$$ExternalSyntheticLambda3, volumeDialogControllerImpl$$ExternalSyntheticLambda3);
            return;
        }
        if (i < 100) {
            this.mAudio.setStreamVolume(i, i2, 0);
            return;
        }
        MediaSessionsCallbacks mediaSessionsCallbacks = this.mMediaSessionsCallbacksW;
        synchronized (mediaSessionsCallbacks.mRemoteStreams) {
            try {
                Iterator it = mediaSessionsCallbacks.mRemoteStreams.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        sessionId = null;
                        break;
                    } else {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Integer) entry.getValue()).equals(Integer.valueOf(i))) {
                            sessionId = (MediaSessions.SessionId) entry.getKey();
                        }
                    }
                }
            } finally {
            }
        }
        if (sessionId == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "setStreamVolume: No token found for stream: ", TAG);
            return;
        }
        MediaSessions mediaSessions = mediaSessionsCallbacks.this$0.mMediaSessions;
        mediaSessions.getClass();
        if (sessionId instanceof MediaSessions.SessionId.Media) {
            MediaSession.Token token = ((MediaSessions.SessionId.Media) sessionId).token;
            String str = MediaSessions.TAG;
            MediaSessions.MediaControllerRecord mediaControllerRecord = (MediaSessions.MediaControllerRecord) mediaSessions.mRecords.get(token);
            if (mediaControllerRecord == null) {
                Log.w(str, "setVolume: No record found for token " + token);
                return;
            } else {
                if (com.android.settingslib.volume.D.BUG) {
                    ExifInterface$$ExternalSyntheticOutline0.m(i2, "Setting level to ", str);
                }
                mediaControllerRecord.controller.setVolumeTo(i2, 0);
                return;
            }
        }
        if (!(sessionId instanceof MediaSessions.SessionId.Routing)) {
            throw new NoWhenBranchMatchedException();
        }
        AppId appId = ((MediaSessions.SessionId.Routing) sessionId).appWithSystemSessionOverride;
        synchronized (mediaSessions.proxyRouters) {
            proxyMediaRouter2Record = (MediaSessions.ProxyMediaRouter2Record) mediaSessions.proxyRouters.get(appId);
        }
        if (proxyMediaRouter2Record != null) {
            if (com.android.settingslib.volume.D.BUG) {
                ExifInterface$$ExternalSyntheticOutline0.m(i2, "Setting level to ", MediaSessions.TAG);
            }
            proxyMediaRouter2Record.mProxyMr2.getSystemController().setVolume(i2);
        } else {
            Log.w(MediaSessions.TAG, "setVolume: No routing session record found for " + appId);
        }
    }

    public final boolean onVolumeChangedW(int i, int i2, boolean z) {
        boolean zShouldShowUI = shouldShowUI(i2);
        boolean z2 = (i2 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0;
        boolean z3 = (i2 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0;
        boolean z4 = (i2 & 128) != 0;
        boolean zUpdateActiveStreamW = zShouldShowUI ? updateActiveStreamW(i) : false;
        int lastAudibleStreamVolume = this.mAudio.getLastAudibleStreamVolume(i);
        boolean zUpdateStreamLevelW = zUpdateActiveStreamW | updateStreamLevelW(i, lastAudibleStreamVolume) | checkRoutedToBluetoothW(zShouldShowUI ? 3 : i);
        C c = this.mCallbacks;
        if (zUpdateStreamLevelW && z) {
            c.onStateChanged(this.mState);
        }
        if (zShouldShowUI) {
            c.onShowRequested(1, this.mKeyguardManager.isKeyguardLocked(), this.mActivityManager.getLockTaskModeState());
        }
        if (z3) {
            c.onShowVibrateHint();
        }
        if (z4) {
            c.onShowSilentHint();
        }
        if (zUpdateStreamLevelW && z2) {
            Events.writeEvent(4, Integer.valueOf(i), Integer.valueOf(lastAudibleStreamVolume));
            c.onVolumeChangedFromKey();
        }
        return zUpdateStreamLevelW;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void removeCallback(VolumeDialogController.Callbacks callbacks) {
        this.mCallbacks.mCallbackMap.remove(callbacks);
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void scheduleTouchFeedback() {
        this.mLastToggledRingerOn = System.currentTimeMillis();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setActiveStream(int i, boolean z) {
        if (!z) {
            this.mWorker.obtainMessage(11, i, 0).sendToTarget();
        } else if (updateActiveStreamW(i)) {
            this.mCallbacks.onStateChanged(this.mState);
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setCaptionsEnabledState(boolean z) {
        this.mWorker.obtainMessage(18, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setRingerMode(int i, boolean z) {
        this.mWorker.obtainMessage(4, i, z ? 1 : 0).sendToTarget();
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void setStreamVolume(int i, int i2, boolean z) {
        if (z) {
            onSetStreamVolumeW(i, i2);
        } else {
            this.mWorker.obtainMessage(10, i, i2).sendToTarget();
        }
    }

    public final void setVolumePolicy(VolumePolicy volumePolicy) {
        this.mVolumePolicy = volumePolicy;
        if (volumePolicy == null) {
            return;
        }
        try {
            this.mAudio.setVolumePolicy(volumePolicy);
        } catch (NoSuchMethodError unused) {
            Log.w(TAG, "No volume policy api");
        }
    }

    public final boolean shouldShowUI(int i) {
        int i2 = this.mWakefulnessLifecycle.mWakefulness;
        return (i2 == 0 || i2 == 3 || !this.mDeviceInteractive || (i & 1) == 0 || !this.mShowVolumeDialog) ? false : true;
    }

    public final VolumeDialogController.StreamState streamStateW(int i) {
        VolumeDialogController.State state = this.mState;
        VolumeDialogController.StreamState streamState = (VolumeDialogController.StreamState) state.states.get(i);
        if (streamState != null) {
            return streamState;
        }
        VolumeDialogController.StreamState streamState2 = new VolumeDialogController.StreamState();
        state.states.put(i, streamState2);
        return streamState2;
    }

    public final boolean updateActiveStreamW(int i) {
        VolumeDialogController.State state = this.mState;
        int i2 = 0;
        if (i == state.activeStream) {
            return false;
        }
        state.activeStream = i;
        Events.writeEvent(2, Integer.valueOf(i));
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline0.m(i, "updateActiveStreamW ", TAG);
        }
        VolumeDialogControllerImpl$$ExternalSyntheticLambda0 volumeDialogControllerImpl$$ExternalSyntheticLambda0 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda0(i2);
        volumeDialogControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        AudioSharingInteractorImpl audioSharingInteractorImpl = this.mAudioSharingInteractor;
        Objects.requireNonNull(audioSharingInteractorImpl);
        VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda1 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1();
        volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$0 = audioSharingInteractorImpl;
        VarHandle.storeStoreFence();
        Context context = this.mContext;
        VolumeDialogControllerImpl$$ExternalSyntheticLambda0 volumeDialogControllerImpl$$ExternalSyntheticLambda02 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda0(1);
        volumeDialogControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        volumeDialogControllerImpl$$ExternalSyntheticLambda02.f$1 = i;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda1, context, volumeDialogControllerImpl$$ExternalSyntheticLambda02, volumeDialogControllerImpl$$ExternalSyntheticLambda0, volumeDialogControllerImpl$$ExternalSyntheticLambda0);
        return true;
    }

    public final boolean updateEffectsSuppressorW(ComponentName componentName) {
        String strTrim;
        VolumeDialogController.State state = this.mState;
        if (Objects.equals(state.effectsSuppressor, componentName)) {
            return false;
        }
        state.effectsSuppressor = componentName;
        PackageManager packageManager = this.mPackageManager;
        if (componentName == null) {
            strTrim = null;
        } else {
            String packageName = componentName.getPackageName();
            try {
                strTrim = Objects.toString(packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager), "").trim();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (strTrim.length() <= 0) {
                strTrim = packageName;
            }
        }
        state.effectsSuppressorName = strTrim;
        Events.writeEvent(14, state.effectsSuppressor, state.effectsSuppressorName);
        return true;
    }

    public final boolean updateRingerModeInternalW(int i) {
        VolumeDialogController.State state = this.mState;
        if (i == state.ringerModeInternal) {
            return false;
        }
        state.ringerModeInternal = i;
        Events.writeEvent(11, Integer.valueOf(i));
        if (state.ringerModeInternal != 2 || System.currentTimeMillis() - this.mLastToggledRingerOn >= 1000) {
            return true;
        }
        try {
            this.mAudioService.playSoundEffect(5, ((UserTrackerImpl) this.mUserTracker).getUserId());
            return true;
        } catch (RemoteException unused) {
            return true;
        }
    }

    public final boolean updateStreamLevelW(int i, int i2) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        if (streamStateStreamStateW.level == i2) {
            return false;
        }
        streamStateStreamStateW.level = i2;
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
            Events.writeEvent(10, Integer.valueOf(i), Integer.valueOf(i2));
        }
        return true;
    }

    public final boolean updateStreamMuteW(int i, boolean z) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        if (streamStateStreamStateW.muted == z) {
            return false;
        }
        streamStateStreamStateW.muted = z;
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
            Events.writeEvent(15, Integer.valueOf(i), Boolean.valueOf(z));
        }
        if (z && (i == 2 || i == 5)) {
            updateRingerModeInternalW(this.mRingerModeObservers.mRingerModeInternal.getValue().intValue());
        }
        return true;
    }

    public final boolean updateStreamRoutedToBluetoothW(int i, boolean z) {
        VolumeDialogController.StreamState streamStateStreamStateW = streamStateW(i);
        if (streamStateStreamStateW.routedToBluetooth == z) {
            return false;
        }
        streamStateStreamStateW.routedToBluetooth = z;
        if (!D.BUG) {
            return true;
        }
        Log.d(TAG, "updateStreamRoutedToBluetoothW stream=" + i + " routedToBluetooth=" + z);
        return true;
    }

    public final boolean updateZenConfig() {
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        int i = consolidatedNotificationPolicy.priorityCategories;
        boolean z = (i & 32) == 0;
        boolean z2 = (i & 64) == 0;
        boolean z3 = (i & 128) == 0;
        boolean zAreAllPriorityOnlyRingerSoundsMuted = ZenModeConfig.areAllPriorityOnlyRingerSoundsMuted(consolidatedNotificationPolicy);
        VolumeDialogController.State state = this.mState;
        if (state.disallowAlarms == z && state.disallowMedia == z2 && state.disallowRinger == zAreAllPriorityOnlyRingerSoundsMuted && state.disallowSystem == z3) {
            return false;
        }
        state.disallowAlarms = z;
        state.disallowMedia = z2;
        state.disallowSystem = z3;
        state.disallowRinger = zAreAllPriorityOnlyRingerSoundsMuted;
        Events.writeEvent(17, BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("disallowAlarms=", " disallowMedia=", " disallowSystem=", z, z2), z3, " disallowRinger=", zAreAllPriorityOnlyRingerSoundsMuted));
        return true;
    }

    public final boolean updateZenModeW() {
        int i = Settings.Global.getInt(this.mContext.getContentResolver(), "zen_mode", 0);
        VolumeDialogController.State state = this.mState;
        if (state.zenMode == i) {
            return false;
        }
        state.zenMode = i;
        Events.writeEvent(13, Integer.valueOf(i));
        return true;
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void userActivity() {
        VolumeDialogComponent volumeDialogComponent = this.mUserActivityListener;
        if (volumeDialogComponent != null) {
            volumeDialogComponent.mKeyguardViewMediator.userActivity();
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController
    public final void vibrate(VibrationEffect vibrationEffect) {
        this.mVibrator.vibrate(vibrationEffect, SONIFICIATION_VIBRATION_ATTRIBUTES);
    }
}
