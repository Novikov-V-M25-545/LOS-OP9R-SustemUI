package com.android.systemui.volume;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.volume.MediaSessions;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeUI implements CoreStartable, ConfigurationController.ConfigurationListener {
    public static final boolean LOGD = Log.isLoggable("VolumeUI", 3);
    public final AudioSharingInteractorImpl mAudioSharingInteractor;
    public final Context mContext;
    public boolean mEnabled;
    public final JavaAdapter mJavaAdapter;
    public VolumeDialogComponent mVolumeComponent;
    public VolumeLogger mVolumeLogger;

    public VolumeUI(Context context, VolumeDialogComponent volumeDialogComponent, AudioSharingInteractorImpl audioSharingInteractorImpl, JavaAdapter javaAdapter, VolumeLogger volumeLogger) {
        this.mContext = context;
        this.mVolumeComponent = volumeDialogComponent;
        this.mAudioSharingInteractor = audioSharingInteractorImpl;
        this.mJavaAdapter = javaAdapter;
        this.mVolumeLogger = volumeLogger;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("mEnabled=");
        printWriter.println(this.mEnabled);
        if (this.mEnabled) {
            this.mVolumeComponent.getClass();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (this.mEnabled) {
            VolumeDialogComponent volumeDialogComponent = this.mVolumeComponent;
            if (volumeDialogComponent.mConfigChanges.applyNewConfig(volumeDialogComponent.mContext.getResources())) {
                volumeDialogComponent.mController.mCallbacks.onConfigurationChanged();
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        VolumeDialogComponent volumeDialogComponent = this.mVolumeComponent;
        boolean z = this.mContext.getResources().getBoolean(R.bool.enable_volume_ui);
        boolean z2 = this.mContext.getResources().getBoolean(R.bool.enable_safety_warning);
        int i = 0;
        int i2 = 1;
        boolean z3 = z || z2;
        this.mEnabled = z3;
        if (z3) {
            VolumeDialogControllerImpl volumeDialogControllerImpl = volumeDialogComponent.mController;
            volumeDialogControllerImpl.mShowVolumeDialog = z;
            volumeDialogControllerImpl.mShowSafetyWarning = z2;
            if (LOGD) {
                Log.d("VolumeUI", "Registering default volume controller");
            }
            VolumeDialogControllerImpl volumeDialogControllerImpl2 = volumeDialogComponent.mController;
            VolumeControllerAdapter volumeControllerAdapter = volumeDialogControllerImpl2.mVolumeControllerAdapter;
            CoroutineTracingKt.launchTraced$default(volumeControllerAdapter.coroutineScope, null, null, null, new VolumeControllerAdapter$collectToController$1(volumeControllerAdapter, volumeDialogControllerImpl2.mVolumeController, null), 7);
            volumeDialogControllerImpl2.setVolumePolicy(volumeDialogControllerImpl2.mVolumePolicy);
            try {
                MediaSessions mediaSessions = volumeDialogControllerImpl2.mMediaSessions;
                MediaSessions.H h = mediaSessions.mHandler;
                if (com.android.settingslib.volume.D.BUG) {
                    Log.d(MediaSessions.TAG, "init");
                }
                mediaSessions.mMgr.addOnActiveSessionsChangedListener(mediaSessions.mSessionsListener, null, h);
                mediaSessions.mInit = true;
                h.sendEmptyMessage(1);
                mediaSessions.mMgr.registerRemoteSessionCallback(mediaSessions.mHandlerExecutor, mediaSessions.mRemoteSessionCallback);
            } catch (SecurityException e) {
                Log.w(VolumeDialogControllerImpl.TAG, "No access to media sessions", e);
            }
            VolumeDialogControllerImpl$$ExternalSyntheticLambda3 volumeDialogControllerImpl$$ExternalSyntheticLambda3 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda3(i2);
            volumeDialogControllerImpl$$ExternalSyntheticLambda3.f$0 = volumeDialogControllerImpl2;
            VarHandle.storeStoreFence();
            JavaAdapter javaAdapter = volumeDialogControllerImpl2.mJavaAdapter;
            AudioSharingInteractorImpl audioSharingInteractorImpl = volumeDialogControllerImpl2.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractorImpl);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda1 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1();
            volumeDialogControllerImpl$$ExternalSyntheticLambda1.f$0 = audioSharingInteractorImpl;
            VarHandle.storeStoreFence();
            Context context = volumeDialogControllerImpl2.mContext;
            VolumeDialogControllerImpl$$ExternalSyntheticLambda3 volumeDialogControllerImpl$$ExternalSyntheticLambda32 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda3(2);
            volumeDialogControllerImpl$$ExternalSyntheticLambda32.f$0 = volumeDialogControllerImpl2;
            VarHandle.storeStoreFence();
            javaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda1, context, volumeDialogControllerImpl$$ExternalSyntheticLambda32, volumeDialogControllerImpl$$ExternalSyntheticLambda3, volumeDialogControllerImpl$$ExternalSyntheticLambda3);
            VolumeUI$$ExternalSyntheticLambda0 volumeUI$$ExternalSyntheticLambda0 = new VolumeUI$$ExternalSyntheticLambda0(i);
            volumeUI$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AudioSharingInteractorImpl audioSharingInteractorImpl2 = this.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractorImpl2);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda1 volumeDialogControllerImpl$$ExternalSyntheticLambda12 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda1();
            volumeDialogControllerImpl$$ExternalSyntheticLambda12.f$0 = audioSharingInteractorImpl2;
            VarHandle.storeStoreFence();
            Context context2 = this.mContext;
            VolumeUI$$ExternalSyntheticLambda0 volumeUI$$ExternalSyntheticLambda02 = new VolumeUI$$ExternalSyntheticLambda0(i2);
            volumeUI$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            this.mJavaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda12, context2, volumeUI$$ExternalSyntheticLambda02, volumeUI$$ExternalSyntheticLambda0, volumeUI$$ExternalSyntheticLambda0);
        }
    }
}
