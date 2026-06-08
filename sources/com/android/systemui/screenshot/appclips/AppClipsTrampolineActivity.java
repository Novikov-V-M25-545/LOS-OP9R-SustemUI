package com.android.systemui.screenshot.appclips;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.util.Log;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.internal.infra.ServiceConnector;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AppClipsTrampolineActivity extends Activity {
    public final ServiceConnector mAppClipsServiceConnector;
    public final Executor mBgExecutor;
    public final BroadcastSender mBroadcastSender;
    public Intent mKillAppClipsBroadcastIntent;
    public final Executor mMainExecutor;
    public final NoteTaskController mNoteTaskController;
    public final PackageManager mPackageManager;
    public final ResultReceiver mResultReceiver;
    public final UiEventLogger mUiEventLogger;
    public UserHandle mUserHandle;
    public static final String EXTRA_SCREENSHOT_URI = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "SCREENSHOT_URI");
    public static final String EXTRA_CLIP_DATA = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "CLIP_DATA");
    public static final String ACTION_FINISH_FROM_TRAMPOLINE = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "FINISH_FROM_TRAMPOLINE");
    public static final String EXTRA_RESULT_RECEIVER = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "RESULT_RECEIVER");
    public static final String EXTRA_CALLING_PACKAGE_NAME = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "CALLING_PACKAGE_NAME");
    public static final String EXTRA_CALLING_PACKAGE_TASK_ID = TextUndoManager$$ExternalSyntheticOutline0.m("AppClipsTrampolineActivity", "CALLING_PACKAGE_TASK_ID");
    public static final PackageManager.ApplicationInfoFlags APPLICATION_INFO_FLAGS = PackageManager.ApplicationInfoFlags.of(0);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppClipsResultReceiver extends ResultReceiver {
        public AppClipsResultReceiver(Handler handler) {
            super(handler);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            if (AppClipsTrampolineActivity.this.isFinishing()) {
                return;
            }
            Intent intent = new Intent();
            int i2 = bundle != null ? bundle.getInt("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", 1) : 1;
            intent.putExtra("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", i2);
            if (i2 == 0) {
                intent.setData((Uri) bundle.getParcelable(AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI, Uri.class));
                String str = AppClipsTrampolineActivity.EXTRA_CLIP_DATA;
                if (bundle.containsKey(str)) {
                    intent.setClipData((ClipData) bundle.getParcelable(str, ClipData.class));
                    boolean z = Build.IS_DEBUGGABLE;
                    String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "";
                    }
                    if (z) {
                        Log.println(3, simpleName, "onReceiveResult: sending notes app ClipData");
                    }
                }
            }
            AppClipsTrampolineActivity appClipsTrampolineActivity = AppClipsTrampolineActivity.this;
            appClipsTrampolineActivity.mKillAppClipsBroadcastIntent = null;
            appClipsTrampolineActivity.mNoteTaskController.showNoteTaskAsUser(NoteTaskEntryPoint.APP_CLIPS, appClipsTrampolineActivity.mUserHandle);
            AppClipsTrampolineActivity.this.setResult(-1, intent);
            AppClipsTrampolineActivity.this.finish();
        }
    }

    public AppClipsTrampolineActivity(Context context, NoteTaskController noteTaskController, PackageManager packageManager, UiEventLogger uiEventLogger, BroadcastSender broadcastSender, Executor executor, Executor executor2, Handler handler) {
        this.mNoteTaskController = noteTaskController;
        this.mPackageManager = packageManager;
        this.mUiEventLogger = uiEventLogger;
        this.mBroadcastSender = broadcastSender;
        this.mBgExecutor = executor;
        this.mMainExecutor = executor2;
        AppClipsResultReceiver appClipsResultReceiver = new AppClipsResultReceiver(handler);
        Parcel parcelObtain = Parcel.obtain();
        appClipsResultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        this.mResultReceiver = resultReceiver;
        this.mAppClipsServiceConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) AppClipsService.class), 1073741857, 0, new AppClipsTrampolineActivity$$ExternalSyntheticLambda1());
    }

    public ResultReceiver getResultReceiverForTest() {
        return this.mResultReceiver;
    }

    public final void logScreenshotTriggeredUiEvent(String str) {
        int i;
        try {
            i = this.mPackageManager.getApplicationInfoAsUser(str, APPLICATION_INFO_FLAGS, this.mUserHandle.getIdentifier()).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.d("AppClipsTrampolineActivity", "Couldn't find notes app UID " + e);
            i = 0;
        }
        this.mUiEventLogger.log(AppClipsEvent.SCREENSHOT_FOR_NOTE_TRIGGERED, i, str);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            return;
        }
        this.mUserHandle = getUser();
        Executor executor = this.mBgExecutor;
        AppClipsTrampolineActivity$$ExternalSyntheticLambda0 appClipsTrampolineActivity$$ExternalSyntheticLambda0 = new AppClipsTrampolineActivity$$ExternalSyntheticLambda0();
        appClipsTrampolineActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(appClipsTrampolineActivity$$ExternalSyntheticLambda0);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Intent intent;
        if (isFinishing() && (intent = this.mKillAppClipsBroadcastIntent) != null) {
            this.mBroadcastSender.sendBroadcast(intent);
        }
        super.onDestroy();
    }

    public final void setErrorResultAndFinish(int i) {
        setResult(-1, new Intent().putExtra("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", i));
        finish();
    }

    public AppClipsTrampolineActivity(ServiceConnector serviceConnector, NoteTaskController noteTaskController, PackageManager packageManager, UiEventLogger uiEventLogger, BroadcastSender broadcastSender, Executor executor, Executor executor2, Handler handler) {
        this.mAppClipsServiceConnector = serviceConnector;
        this.mNoteTaskController = noteTaskController;
        this.mPackageManager = packageManager;
        this.mUiEventLogger = uiEventLogger;
        this.mBroadcastSender = broadcastSender;
        this.mBgExecutor = executor;
        this.mMainExecutor = executor2;
        AppClipsResultReceiver appClipsResultReceiver = new AppClipsResultReceiver(handler);
        Parcel parcelObtain = Parcel.obtain();
        appClipsResultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        this.mResultReceiver = resultReceiver;
    }
}
