package com.android.systemui.screenrecord;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.recordissue.ScreenRecordingStartTimeStore;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.domain.ScreenRecordingPreferenceUtil;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.wm.shell.R;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class RecordingService extends Service implements ScreenMediaRecorder.ScreenMediaRecorderListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    static final String GROUP_KEY_ERROR_SAVING = "screen_record_error_saving";
    static final String GROUP_KEY_SAVED = "screen_record_saved";
    public final ScreenRecordUxController mController;
    public boolean mHEVC;
    public final KeyguardDismissUtil mKeyguardDismissUtil;
    public final Executor mLongExecutor;
    public boolean mLongerDuration;
    public boolean mLowQuality;
    public final Handler mMainHandler;
    public final NotificationManager mNotificationManager;
    public ScreenMediaRecorder mRecorder;
    public final ScreenRecordingStartTimeStore mScreenRecordingStartTimeStore;
    public boolean mShowTaps;
    public RecordingServiceStrings mStrings;
    public final UiEventLogger mUiEventLogger;
    public final UserContextProvider mUserContextTracker;
    public ScreenRecordingAudioSource mAudioSource = ScreenRecordingAudioSource.NONE;
    public int mNotificationId = 4273;
    public final ScreenRecordingPreferenceUtil mPreferenceUtil = new ScreenRecordingPreferenceUtil(this);

    public RecordingService(ScreenRecordUxController screenRecordUxController, Executor executor, Handler handler, UiEventLogger uiEventLogger, NotificationManager notificationManager, UserContextProvider userContextProvider, KeyguardDismissUtil keyguardDismissUtil, ScreenRecordingStartTimeStore screenRecordingStartTimeStore) {
        this.mController = screenRecordUxController;
        this.mLongExecutor = executor;
        this.mMainHandler = handler;
        this.mUiEventLogger = uiEventLogger;
        this.mNotificationManager = notificationManager;
        this.mUserContextTracker = userContextProvider;
        this.mKeyguardDismissUtil = keyguardDismissUtil;
        this.mScreenRecordingStartTimeStore = screenRecordingStartTimeStore;
    }

    public final void createErrorNotification(UserHandle userHandle, String str, String str2, int i) {
        postGroupSummaryNotification(userHandle, str, str2, i);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        startForeground(this.mNotificationId, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).addExtras(bundle).build());
    }

    public void createErrorSavingNotification(UserHandle userHandle) {
        createErrorNotification(userHandle, strings().getSaveError(), GROUP_KEY_ERROR_SAVING, 4275);
    }

    public void createErrorStartingNotification(UserHandle userHandle) {
        createErrorNotification(userHandle, strings().getStartError(), "screen_record_error_starting", 4276);
    }

    public Notification createProcessingNotification() {
        String ongoingRecording = this.mAudioSource == ScreenRecordingAudioSource.NONE ? strings().getOngoingRecording() : strings().res.getString(R.string.screenrecord_ongoing_screen_and_audio);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        return new Notification.Builder(this, getChannelId()).setContentTitle(ongoingRecording).setContentText(strings().getBackgroundProcessingLabel()).setSmallIcon(R.drawable.ic_screenrecord).setGroup(GROUP_KEY_SAVED).addExtras(bundle).build();
    }

    public void createRecordingNotification() {
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        startForeground(this.mNotificationId, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(this.mAudioSource == ScreenRecordingAudioSource.NONE ? strings().getOngoingRecording() : strings().res.getString(R.string.screenrecord_ongoing_screen_and_audio)).setUsesChronometer(true).setColorized(true).setColor(getResources().getColor(R.color.GM2_red_700)).setOngoing(true).setForegroundServiceBehavior(1).addAction(new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_android), strings().res.getString(R.string.screenrecord_stop_label), PendingIntent.getService(this, 2, new Intent(this, getClass()).setAction("com.android.systemui.screenrecord.STOP_FROM_NOTIF").putExtra("extra_stopReason", 1), 201326592)).build()).addExtras(bundle).build());
    }

    public Notification createSaveNotification(ScreenMediaRecorder.SavedRecording savedRecording) {
        Uri uri = savedRecording != null ? savedRecording.mUri : null;
        Intent dataAndType = new Intent("android.intent.action.VIEW").setFlags(268435457).setDataAndType(uri, "video/mp4");
        Notification.Action actionBuild = new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_screenrecord), strings().res.getString(R.string.screenrecord_share_label), PendingIntent.getService(this, 2, new Intent(this, getClass()).setAction("com.android.systemui.screenrecord.SHARE").putExtra("extra_path", uri).putExtra("notification_id", this.mNotificationId), 201326592)).build();
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        Notification.Builder builderAddExtras = new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(strings().getSaveTitle()).setContentText(strings().res.getString(R.string.screenrecord_save_text)).setContentIntent(PendingIntent.getActivity(this, 2, dataAndType, 67108864)).addAction(actionBuild).setAutoCancel(true).setGroup(GROUP_KEY_SAVED).addExtras(bundle);
        Icon icon = savedRecording != null ? savedRecording.mThumbnailIcon : null;
        if (icon != null) {
            builderAddExtras.setStyle(new Notification.BigPictureStyle().bigPicture(icon).showBigPictureWhenCollapsed(true));
        }
        return builderAddExtras.build();
    }

    public String getChannelId() {
        return "screen_record";
    }

    public ScreenMediaRecorder getRecorder() {
        return this.mRecorder;
    }

    public String getTag() {
        return "RecordingService";
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onInfo(int i) {
        Log.d(getTag(), "Media recorder info: " + i);
        Intent intentPutExtra = new Intent(this, (Class<?>) RecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", getUserId());
        intentPutExtra.putExtra("extra_stopReason", 10);
        onStartCommand(intentPutExtra, 0, 0);
    }

    public void onRecordingSaved(ScreenMediaRecorder.SavedRecording savedRecording, UserHandle userHandle) {
        this.mNotificationManager.notifyAsUser(null, this.mNotificationId, createSaveNotification(savedRecording), userHandle);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String action;
        int iMyUid;
        UserHandle userHandle;
        if (intent == null) {
            return 2;
        }
        action = intent.getAction();
        Log.d(getTag(), "onStartCommand " + action);
        NotificationChannel notificationChannel = new NotificationChannel(getChannelId(), getString(R.string.screenrecord_title), 3);
        notificationChannel.setDescription(getString(R.string.screenrecord_channel_description));
        notificationChannel.enableVibration(true);
        this.mNotificationManager.createNotificationChannel(notificationChannel);
        iMyUid = Process.myUid();
        userHandle = new UserHandle(((UserTrackerImpl) this.mUserContextTracker).getUserContext().getUserId());
        action.hashCode();
        switch (action) {
            case "com.android.systemui.screenrecord.SHARE":
                Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("video/mp4").putExtra("android.intent.extra.STREAM", (Uri) intent.getParcelableExtra("extra_path", Uri.class));
                KeyguardDismissUtil keyguardDismissUtil = this.mKeyguardDismissUtil;
                RecordingService$$ExternalSyntheticLambda1 recordingService$$ExternalSyntheticLambda1 = new RecordingService$$ExternalSyntheticLambda1();
                recordingService$$ExternalSyntheticLambda1.f$0 = this;
                recordingService$$ExternalSyntheticLambda1.f$1 = intentPutExtra;
                recordingService$$ExternalSyntheticLambda1.f$2 = userHandle;
                VarHandle.storeStoreFence();
                keyguardDismissUtil.executeWhenUnlocked(recordingService$$ExternalSyntheticLambda1, false, false);
                closeSystemDialogs();
                return 1;
            case "com.android.systemui.screenrecord.START":
                this.mNotificationId = ((int) SystemClock.uptimeMillis()) + 4273;
                this.mAudioSource = ScreenRecordingAudioSource.values()[intent.getIntExtra("extra_useAudio", 0)];
                Log.d(getTag(), "recording with audio source " + this.mAudioSource);
                this.mShowTaps = intent.getBooleanExtra("extra_showTaps", false);
                this.mLowQuality = intent.getBooleanExtra("extra_lowQuality", false);
                this.mLongerDuration = intent.getBooleanExtra("extra_longerDuration", false);
                this.mHEVC = intent.getBooleanExtra("extra_HEVC", true);
                MediaProjectionCaptureTarget mediaProjectionCaptureTarget = (MediaProjectionCaptureTarget) intent.getParcelableExtra("extra_captureTarget", MediaProjectionCaptureTarget.class);
                Settings.System.getInt(getApplicationContext().getContentResolver(), "show_touches", 0);
                int intExtra = intent.getIntExtra("extra_displayId", 0);
                this.mPreferenceUtil.updateShowTaps(this.mShowTaps);
                this.mRecorder = new ScreenMediaRecorder(((UserTrackerImpl) this.mUserContextTracker).getUserContext(), this.mMainHandler, iMyUid, this.mAudioSource, mediaProjectionCaptureTarget, intExtra, this, false, false, false);
                boolean z = this.mLowQuality;
                if (getRecorder() != null) {
                    getRecorder().mLowQuality = z;
                }
                boolean z2 = this.mLongerDuration;
                if (getRecorder() != null) {
                    getRecorder().mLongerDuration = z2;
                }
                boolean z3 = this.mHEVC;
                if (getRecorder() != null) {
                    getRecorder().mHEVC = z3;
                }
                try {
                    getRecorder().start();
                    updateState(true);
                    createRecordingNotification();
                    this.mUiEventLogger.log(Events$ScreenRecordEvent.SCREEN_RECORD_START);
                    return 1;
                } catch (RemoteException | IOException | RuntimeException e) {
                    showErrorToast(R.string.screenrecord_start_error);
                    e.printStackTrace();
                    updateState(false);
                    createErrorStartingNotification(userHandle);
                    stopForeground(2);
                    stopSelf();
                    return 2;
                }
            case "com.android.systemui.screenrecord.STOP":
            case "com.android.systemui.screenrecord.STOP_FROM_NOTIF":
                if ("com.android.systemui.screenrecord.STOP_FROM_NOTIF".equals(action)) {
                    this.mUiEventLogger.log(Events$ScreenRecordEvent.SCREEN_RECORD_END_NOTIFICATION);
                } else {
                    this.mUiEventLogger.log(Events$ScreenRecordEvent.SCREEN_RECORD_END_QS_TILE);
                }
                stopService(intent.getIntExtra("android.intent.extra.user_handle", -1), intent.getIntExtra("extra_stopReason", this.mController.getStopReason()));
                return 1;
            case "com.android.systemui.screenrecord.START_NOTIF":
                createRecordingNotification();
                this.mUiEventLogger.log(Events$ScreenRecordEvent.SCREEN_RECORD_START);
                return 1;
            default:
                return 1;
        }
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStarted() throws JSONException {
        ScreenRecordingStartTimeStore screenRecordingStartTimeStore = this.mScreenRecordingStartTimeStore;
        screenRecordingStartTimeStore.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        screenRecordingStartTimeStore.userIdToScreenRecordingStartTime.put(((UserTrackerImpl) screenRecordingStartTimeStore.userTracker).getUserId(), new JSONObject().put("elapsedRealTimeNanos", jElapsedRealtimeNanos).put("realToElapsedTimeOffsetNanos", TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()) - SystemClock.elapsedRealtimeNanos()));
    }

    @Override // com.android.systemui.screenrecord.ScreenMediaRecorder.ScreenMediaRecorderListener
    public final void onStopped(int i) {
        if (this.mController.isRecording()) {
            Log.d(getTag(), "Stopping recording for user " + i + " because the system requested the stop");
            stopService(i, 0);
        }
    }

    public final void postGroupSummaryNotification(UserHandle userHandle, String str, String str2, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", strings().getTitle());
        this.mNotificationManager.notifyAsUser(getTag(), i, new Notification.Builder(this, getChannelId()).setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).setGroupSummary(true).setExtras(bundle).build(), userHandle);
    }

    public RecordingServiceStrings provideRecordingServiceStrings() {
        return new RecordingServiceStrings(getResources());
    }

    public final void saveRecording(int i) {
        UserHandle userHandle = new UserHandle(i);
        this.mNotificationManager.notifyAsUser(null, this.mNotificationId, createProcessingNotification(), userHandle);
        Executor executor = this.mLongExecutor;
        RecordingService$$ExternalSyntheticLambda0 recordingService$$ExternalSyntheticLambda0 = new RecordingService$$ExternalSyntheticLambda0();
        recordingService$$ExternalSyntheticLambda0.f$0 = this;
        recordingService$$ExternalSyntheticLambda0.f$1 = userHandle;
        VarHandle.storeStoreFence();
        executor.execute(recordingService$$ExternalSyntheticLambda0);
    }

    public void showErrorToast(int i) {
        Toast.makeText(this, i, 1).show();
    }

    public final void stopService(int i, int i2) {
        if (i == -1) {
            i = ((UserTrackerImpl) this.mUserContextTracker).getUserContext().getUserId();
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Stopping service without specifying user! ", getTag());
        }
        UserHandle userHandle = new UserHandle(i);
        ExifInterface$$ExternalSyntheticOutline0.m(i, "notifying for user ", getTag());
        this.mPreferenceUtil.restoreShowTapsSetting();
        try {
            if (getRecorder() != null) {
                getRecorder().end(i2);
            }
            saveRecording(i);
        } catch (RuntimeException e) {
            if (getRecorder() != null) {
                getRecorder().release();
            }
            showErrorToast(R.string.screenrecord_save_error);
            Log.e(getTag(), "stopRecording called, but there was an error when ending recording");
            e.printStackTrace();
            createErrorSavingNotification(userHandle);
        } catch (Throwable th) {
            if (getRecorder() != null) {
                getRecorder().release();
            }
            throw new RuntimeException(th);
        }
        updateState(false);
        stopForeground(2);
        stopSelf();
    }

    public final RecordingServiceStrings strings() {
        if (this.mStrings == null) {
            this.mStrings = provideRecordingServiceStrings();
        }
        return this.mStrings;
    }

    public final void updateState(boolean z) {
        if (((UserTrackerImpl) this.mUserContextTracker).getUserContext().getUserId() == 0) {
            this.mController.updateState(z);
            return;
        }
        Intent intent = new Intent("com.android.systemui.screenrecord.UPDATE_STATE");
        intent.putExtra("extra_state", z);
        intent.addFlags(1073741824);
        sendBroadcast(intent, "com.android.systemui.permission.SELF");
    }
}
