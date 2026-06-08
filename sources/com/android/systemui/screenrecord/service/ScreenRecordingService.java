package com.android.systemui.screenrecord.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.ScreenRecordingPreferenceUtil;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ScreenRecordingService extends Service implements LifecycleOwner {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final DefaultIoScheduler backgroundContext;
    public final BinderInterface binder;
    public IScreenRecordingServiceCallback callback;
    public final Function1 createNotificationInteractor;
    public Lazy lifecycleRegistry$delegate;
    public ScreenRecordingServiceNotificationInteractor notificationInteractor;
    public final Function3 onRecordingSaved;
    public ScreenRecordingPreferenceUtil preferenceUtil;
    public RecordingContext recordingContext;
    public final ScreenRecordingService$screenMediaRecorderListener$1 screenMediaRecorderListener;
    public final String tag;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RecordingContext {
        public ScreenRecordingAudioSource audioSource;
        public MediaProjectionCaptureTarget captureTarget;
        public int displayId;
        public int notificationId;
        public boolean originalShouldShowTouches;
        public ScreenMediaRecorder recorder;
        public boolean shouldShowTaps;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecordingContext)) {
                return false;
            }
            RecordingContext recordingContext = (RecordingContext) obj;
            return Intrinsics.areEqual(this.recorder, recordingContext.recorder) && this.originalShouldShowTouches == recordingContext.originalShouldShowTouches && Intrinsics.areEqual(this.captureTarget, recordingContext.captureTarget) && this.audioSource == recordingContext.audioSource && this.displayId == recordingContext.displayId && this.shouldShowTaps == recordingContext.shouldShowTaps && this.notificationId == recordingContext.notificationId;
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(this.recorder.hashCode() * 31, 31, this.originalShouldShowTouches);
            MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
            return Integer.hashCode(this.notificationId) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, (this.audioSource.hashCode() + ((iM + (mediaProjectionCaptureTarget == null ? 0 : mediaProjectionCaptureTarget.hashCode())) * 31)) * 31, 31), 31, this.shouldShowTaps);
        }

        public final String toString() {
            ScreenMediaRecorder screenMediaRecorder = this.recorder;
            boolean z = this.originalShouldShowTouches;
            MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
            ScreenRecordingAudioSource screenRecordingAudioSource = this.audioSource;
            int i = this.displayId;
            boolean z2 = this.shouldShowTaps;
            int i2 = this.notificationId;
            StringBuilder sb = new StringBuilder("RecordingContext(recorder=");
            sb.append(screenMediaRecorder);
            sb.append(", originalShouldShowTouches=");
            sb.append(z);
            sb.append(", captureTarget=");
            sb.append(mediaProjectionCaptureTarget);
            sb.append(", audioSource=");
            sb.append(screenRecordingAudioSource);
            sb.append(", displayId=");
            sb.append(i);
            sb.append(", shouldShowTaps=");
            sb.append(z2);
            sb.append(", notificationId=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
        }
    }

    public ScreenRecordingService(String str, Function1 function1, Function3 function3) {
        ComponentService$$ExternalSyntheticLambda0 componentService$$ExternalSyntheticLambda0 = new ComponentService$$ExternalSyntheticLambda0();
        componentService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleRegistry$delegate = LazyKt__LazyJVMKt.lazy(componentService$$ExternalSyntheticLambda0);
        this.tag = str;
        this.createNotificationInteractor = function1;
        this.onRecordingSaved = function3;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        this.backgroundContext = DefaultIoScheduler.INSTANCE;
        this.binder = new BinderInterface();
        ScreenRecordingService$screenMediaRecorderListener$1 screenRecordingService$screenMediaRecorderListener$1 = new ScreenRecordingService$screenMediaRecorderListener$1();
        screenRecordingService$screenMediaRecorderListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenMediaRecorderListener = screenRecordingService$screenMediaRecorderListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$saveRecording(com.android.systemui.screenrecord.service.ScreenRecordingService r7, com.android.systemui.screenrecord.service.ScreenRecordingService.RecordingContext r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1 r0 = (com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1 r0 = new com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r8 = r0.L$0
            com.android.systemui.screenrecord.service.ScreenRecordingService$RecordingContext r8 = (com.android.systemui.screenrecord.service.ScreenRecordingService.RecordingContext) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L64
        L2f:
            r9 = move-exception
            goto Lb0
        L32:
            r9 = move-exception
            goto L74
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = r7.tag     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r2 = "Saving screen recording"
            android.util.Log.d(r9, r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor r9 = r7.notificationInteractor     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            if (r9 != 0) goto L4b
            r9 = r4
        L4b:
            int r2 = r8.notificationId     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            com.android.systemui.screenrecord.ScreenRecordingAudioSource r5 = r8.audioSource     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r9.notifyProcessing(r2, r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            kotlinx.coroutines.scheduling.DefaultIoScheduler r9 = r7.backgroundContext     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$savedRecording$1 r2 = new com.android.systemui.screenrecord.service.ScreenRecordingService$saveRecording$savedRecording$1     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r8, r7, r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r0.label = r3     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            if (r9 != r1) goto L64
            return r1
        L64:
            com.android.systemui.screenrecord.ScreenMediaRecorder$SavedRecording r9 = (com.android.systemui.screenrecord.ScreenMediaRecorder.SavedRecording) r9     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            kotlin.jvm.functions.Function3 r0 = r7.onRecordingSaved     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r0.invoke(r7, r8, r9)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            com.android.systemui.screenrecord.ScreenMediaRecorder r8 = r8.recorder
        L6d:
            r8.release()
            r7.stopSelf()
            goto Lad
        L74:
            com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor r0 = r7.notificationInteractor     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L79
            goto L7a
        L79:
            r4 = r0
        L7a:
            int r0 = r8.notificationId     // Catch: java.lang.Throwable -> L2f
            com.android.systemui.screenrecord.RecordingServiceStrings r1 = r4.strings     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r1.getSaveError()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = "screen_record_error_saving"
            r6 = 4275(0x10b3, float:5.99E-42)
            r4.notifyGroupSummary(r6, r2, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = r1.getSaveError()     // Catch: java.lang.Throwable -> L2f
            android.app.Notification r1 = r4.createErrorNotification(r1, r5)     // Catch: java.lang.Throwable -> L2f
            android.app.NotificationManager r2 = r4.notificationManager     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = "ScreenRecordingService"
            r2.notify(r4, r0, r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r7.tag     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = "Error saving screen recording"
            android.util.Log.e(r0, r1, r9)     // Catch: java.lang.Throwable -> L2f
            r9 = 2131954351(0x7f130aaf, float:1.9545199E38)
            android.widget.Toast r9 = android.widget.Toast.makeText(r7, r9, r3)     // Catch: java.lang.Throwable -> L2f
            r9.show()     // Catch: java.lang.Throwable -> L2f
            com.android.systemui.screenrecord.ScreenMediaRecorder r8 = r8.recorder
            goto L6d
        Lad:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lb0:
            com.android.systemui.screenrecord.ScreenMediaRecorder r8 = r8.recorder
            r8.release()
            r7.stopSelf()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.service.ScreenRecordingService.access$saveRecording(com.android.systemui.screenrecord.service.ScreenRecordingService, com.android.systemui.screenrecord.service.ScreenRecordingService$RecordingContext, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (LifecycleRegistry) this.lifecycleRegistry$delegate.getValue();
    }

    public final void launchCallbackAction(Function1 function1) {
        IScreenRecordingServiceCallback iScreenRecordingServiceCallback = this.callback;
        if (iScreenRecordingServiceCallback != null) {
            BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), this.backgroundContext, null, new ScreenRecordingService$launchCallbackAction$1$1(function1, iScreenRecordingServiceCallback, null), 2);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        onCreate$com$android$systemui$screenrecord$service$ComponentService();
        this.notificationInteractor = (ScreenRecordingServiceNotificationInteractor) this.createNotificationInteractor.invoke(this);
        this.preferenceUtil = new ScreenRecordingPreferenceUtil(this);
    }

    public final void onCreate$com$android$systemui$screenrecord$service$ComponentService() {
        super.onCreate();
        ((LifecycleRegistry) this.lifecycleRegistry$delegate.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ((LifecycleRegistry) this.lifecycleRegistry$delegate.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.android.systemui.screenrecord.ScreenRecordingService.ACTION_STOP")) {
            return 2;
        }
        ScreenRecordingService$$ExternalSyntheticLambda2 screenRecordingService$$ExternalSyntheticLambda2 = new ScreenRecordingService$$ExternalSyntheticLambda2();
        screenRecordingService$$ExternalSyntheticLambda2.f$0 = this;
        screenRecordingService$$ExternalSyntheticLambda2.f$1 = intent;
        VarHandle.storeStoreFence();
        launchCallbackAction(screenRecordingService$$ExternalSyntheticLambda2);
        return 2;
    }

    public ScreenRecordingService() {
        this("ScreenRecordingService", new ScreenRecordingService$$ExternalSyntheticLambda0(0), new ScreenRecordingService$$ExternalSyntheticLambda1());
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BinderInterface extends Binder implements IScreenRecordingService {
        public static final /* synthetic */ int $r8$clinit = 0;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract /* synthetic */ class EntriesMappings {
            public static final /* synthetic */ EnumEntries entries$0 = EnumEntriesKt.enumEntries(ScreenRecordingAudioSource.values());
        }

        public BinderInterface() {
            attachInterface(this, "com.android.systemui.screenrecord.service.IScreenRecordingService");
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IScreenRecordingServiceCallback iScreenRecordingServiceCallback;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.systemui.screenrecord.service.IScreenRecordingService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.systemui.screenrecord.service.IScreenRecordingService");
                return true;
            }
            if (i == 1) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    iScreenRecordingServiceCallback = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IScreenRecordingServiceCallback)) {
                        IScreenRecordingServiceCallback$Stub$Proxy iScreenRecordingServiceCallback$Stub$Proxy = new IScreenRecordingServiceCallback$Stub$Proxy();
                        iScreenRecordingServiceCallback$Stub$Proxy.mRemote = strongBinder;
                        iScreenRecordingServiceCallback = iScreenRecordingServiceCallback$Stub$Proxy;
                    } else {
                        iScreenRecordingServiceCallback = (IScreenRecordingServiceCallback) iInterfaceQueryLocalInterface;
                    }
                }
                parcel.enforceNoDataAvail();
                ScreenRecordingService.this.callback = iScreenRecordingServiceCallback;
                parcel2.writeNoException();
            } else if (i == 2) {
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                stopRecording(i3);
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                MediaProjectionCaptureTarget mediaProjectionCaptureTarget = (MediaProjectionCaptureTarget) parcel.readTypedObject(MediaProjectionCaptureTarget.CREATOR);
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                boolean z = parcel.readBoolean();
                boolean z2 = parcel.readBoolean();
                boolean z3 = parcel.readBoolean();
                boolean z4 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                startRecording(mediaProjectionCaptureTarget, i4, i5, z, z2, z3, z4);
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public final void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback) {
            ScreenRecordingService.this.callback = iScreenRecordingServiceCallback;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public final void startRecording(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
            ScreenRecordingAudioSource screenRecordingAudioSource = (ScreenRecordingAudioSource) EntriesMappings.entries$0.get(i);
            int mostSignificantBits = (int) UUID.randomUUID().getMostSignificantBits();
            ScreenRecordingService screenRecordingService = ScreenRecordingService.this;
            int i3 = ScreenRecordingService.$r8$clinit;
            boolean z5 = Settings.System.getInt(screenRecordingService.getContentResolver(), "show_touches", 0) != 0;
            ScreenMediaRecorder screenMediaRecorder = new ScreenMediaRecorder(ScreenRecordingService.this, new Handler(Looper.getMainLooper()), Process.myUid(), screenRecordingAudioSource, mediaProjectionCaptureTarget, i2, ScreenRecordingService.this.screenMediaRecorderListener, z2, z3, z4);
            RecordingContext recordingContext = new RecordingContext();
            recordingContext.recorder = screenMediaRecorder;
            recordingContext.originalShouldShowTouches = z5;
            recordingContext.captureTarget = mediaProjectionCaptureTarget;
            recordingContext.audioSource = screenRecordingAudioSource;
            recordingContext.displayId = i2;
            recordingContext.shouldShowTaps = z;
            recordingContext.notificationId = mostSignificantBits;
            VarHandle.storeStoreFence();
            ScreenRecordingService screenRecordingService2 = ScreenRecordingService.this;
            screenRecordingService2.recordingContext = recordingContext;
            try {
                Log.d(screenRecordingService2.tag, "Starting screen recording user=" + screenRecordingService2.getUserId() + " " + recordingContext);
                ScreenRecordingPreferenceUtil screenRecordingPreferenceUtil = screenRecordingService2.preferenceUtil;
                if (screenRecordingPreferenceUtil == null) {
                    screenRecordingPreferenceUtil = null;
                }
                screenRecordingPreferenceUtil.updateShowTaps(z);
                screenMediaRecorder.start();
                ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor = screenRecordingService2.notificationInteractor;
                if (screenRecordingServiceNotificationInteractor == null) {
                    screenRecordingServiceNotificationInteractor = null;
                }
                screenRecordingServiceNotificationInteractor.notifyRecording(mostSignificantBits, screenRecordingAudioSource);
            } catch (Exception e) {
                ScreenRecordingPreferenceUtil screenRecordingPreferenceUtil2 = screenRecordingService2.preferenceUtil;
                if (screenRecordingPreferenceUtil2 == null) {
                    screenRecordingPreferenceUtil2 = null;
                }
                screenRecordingPreferenceUtil2.restoreShowTapsSetting();
                Log.d(screenRecordingService2.tag, "Error starting screen recording", e);
                ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor2 = screenRecordingService2.notificationInteractor;
                ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor3 = screenRecordingServiceNotificationInteractor2 != null ? screenRecordingServiceNotificationInteractor2 : null;
                int i4 = recordingContext.notificationId;
                RecordingServiceStrings recordingServiceStrings = screenRecordingServiceNotificationInteractor3.strings;
                screenRecordingServiceNotificationInteractor3.notifyGroupSummary(4276, recordingServiceStrings.getStartError(), "screen_record_error_starting");
                screenRecordingServiceNotificationInteractor3.notificationManager.notify("ScreenRecordingService", i4, screenRecordingServiceNotificationInteractor3.createErrorNotification(recordingServiceStrings.getStartError(), "screen_record_error_starting"));
                Toast.makeText(screenRecordingService2, R.string.screenrecord_start_error, 1).show();
                screenRecordingService2.stopSelf();
            }
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
        public final void stopRecording(int i) {
            ScreenRecordingService screenRecordingService = ScreenRecordingService.this;
            RecordingContext recordingContext = screenRecordingService.recordingContext;
            if (recordingContext != null) {
                ScreenMediaRecorder screenMediaRecorder = recordingContext.recorder;
                try {
                    Log.d(screenRecordingService.tag, "Stopping screen recording reason=" + i);
                    screenRecordingService.recordingContext = null;
                    ScreenRecordingPreferenceUtil screenRecordingPreferenceUtil = screenRecordingService.preferenceUtil;
                    if (screenRecordingPreferenceUtil == null) {
                        screenRecordingPreferenceUtil = null;
                    }
                    screenRecordingPreferenceUtil.restoreShowTapsSetting();
                    screenMediaRecorder.end(i);
                    BuildersKt.launch$default(LifecycleKt.getCoroutineScope(screenRecordingService.getLifecycle()), null, null, new ScreenRecordingService$stopRecording$1(recordingContext, screenRecordingService, null), 3);
                } catch (Exception e) {
                    ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor = screenRecordingService.notificationInteractor;
                    ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor2 = screenRecordingServiceNotificationInteractor != null ? screenRecordingServiceNotificationInteractor : null;
                    int i2 = recordingContext.notificationId;
                    RecordingServiceStrings recordingServiceStrings = screenRecordingServiceNotificationInteractor2.strings;
                    screenRecordingServiceNotificationInteractor2.notifyGroupSummary(4275, recordingServiceStrings.getSaveError(), "screen_record_error_saving");
                    screenRecordingServiceNotificationInteractor2.notificationManager.notify("ScreenRecordingService", i2, screenRecordingServiceNotificationInteractor2.createErrorNotification(recordingServiceStrings.getSaveError(), "screen_record_error_saving"));
                    Log.e(screenRecordingService.tag, "Error stopping screen recording", e);
                    Toast.makeText(screenRecordingService, R.string.screenrecord_save_error, 1).show();
                    screenMediaRecorder.release();
                    screenRecordingService.stopSelf();
                }
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
