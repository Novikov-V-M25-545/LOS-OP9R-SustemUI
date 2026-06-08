package com.android.systemui.clipboardoverlay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.util.Log;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.View;
import android.widget.LinearLayout;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenshot.TimeoutHandler;
import com.android.systemui.settings.UserTracker;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ClipboardOverlayController_Factory implements Provider {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.BroadcastReceiver, com.android.systemui.clipboardoverlay.ClipboardOverlayController$2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.BroadcastReceiver, com.android.systemui.clipboardoverlay.ClipboardOverlayController$2] */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.android.systemui.clipboardoverlay.ClipboardInputEventReceiver$monitorOutsideTouches$1$1] */
    public static ClipboardOverlayController newInstance(Context context, ClipboardOverlayView clipboardOverlayView, ClipboardOverlayWindow clipboardOverlayWindow, BroadcastDispatcher broadcastDispatcher, BroadcastSender broadcastSender, TimeoutHandler timeoutHandler, ActivityStarter activityStarter, UserTracker userTracker, ClipboardOverlayUtils clipboardOverlayUtils, Executor executor, ClipboardImageLoader clipboardImageLoader, ClipboardTransitionExecutor clipboardTransitionExecutor, ClipboardInputEventReceiver clipboardInputEventReceiver, ClipboardIndicationProviderImpl clipboardIndicationProviderImpl, UiEventLogger uiEventLogger, IntentCreator intentCreator) {
        final ClipboardOverlayController clipboardOverlayController = new ClipboardOverlayController();
        clipboardOverlayController.mContext = context;
        clipboardOverlayController.mBroadcastDispatcher = broadcastDispatcher;
        clipboardOverlayController.mClipboardImageLoader = clipboardImageLoader;
        clipboardOverlayController.mTransitionExecutor = clipboardTransitionExecutor;
        clipboardOverlayController.mClipboardInputEventReceiver = clipboardInputEventReceiver;
        clipboardOverlayController.mActivityStarter = activityStarter;
        ClipboardOverlayController.ClipboardLogger clipboardLogger = new ClipboardOverlayController.ClipboardLogger();
        final int i = 0;
        clipboardLogger.mGuarded = false;
        clipboardLogger.mUiEventLogger = uiEventLogger;
        VarHandle.storeStoreFence();
        clipboardOverlayController.mClipboardLogger = clipboardLogger;
        clipboardOverlayController.mIntentCreator = intentCreator;
        clipboardOverlayController.mView = clipboardOverlayView;
        clipboardOverlayController.mWindow = clipboardOverlayWindow;
        ClipboardOverlayController$$ExternalSyntheticLambda0 clipboardOverlayController$$ExternalSyntheticLambda0 = new ClipboardOverlayController$$ExternalSyntheticLambda0();
        clipboardOverlayController$$ExternalSyntheticLambda0.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(i);
        clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.mOnKeyboardChangeListener = clipboardOverlayController$$ExternalSyntheticLambda0;
        clipboardOverlayWindow.mOnOrientationChangeListener = clipboardOverlayController$$ExternalSyntheticLambda1;
        View decorView = clipboardOverlayWindow.getDecorView();
        if (!decorView.isAttachedToWindow()) {
            clipboardOverlayWindow.mWindowManager.addView(decorView, clipboardOverlayWindow.mWindowLayoutParams);
            decorView.requestApplyInsets();
        }
        ClipboardOverlayWindow$$ExternalSyntheticLambda0 clipboardOverlayWindow$$ExternalSyntheticLambda0 = new ClipboardOverlayWindow$$ExternalSyntheticLambda0();
        clipboardOverlayWindow$$ExternalSyntheticLambda0.f$0 = clipboardOverlayWindow;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.withWindowAttached(clipboardOverlayWindow$$ExternalSyntheticLambda0);
        clipboardOverlayController.mTimeoutHandler = timeoutHandler;
        timeoutHandler.mDefaultTimeout = 6000;
        clipboardOverlayController.mClipboardUtils = clipboardOverlayUtils;
        clipboardOverlayController.mBgExecutor = executor;
        clipboardOverlayView.mCallbacks = clipboardOverlayController;
        View view = clipboardOverlayView.mClipboardPreview;
        ClipboardOverlayView$$ExternalSyntheticLambda4 clipboardOverlayView$$ExternalSyntheticLambda4 = new ClipboardOverlayView$$ExternalSyntheticLambda4(i);
        clipboardOverlayView$$ExternalSyntheticLambda4.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        view.setOnClickListener(clipboardOverlayView$$ExternalSyntheticLambda4);
        LinearLayout linearLayout = clipboardOverlayView.mMinimizedPreview;
        final int i2 = 1;
        ClipboardOverlayView$$ExternalSyntheticLambda4 clipboardOverlayView$$ExternalSyntheticLambda42 = new ClipboardOverlayView$$ExternalSyntheticLambda4(i2);
        clipboardOverlayView$$ExternalSyntheticLambda42.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(clipboardOverlayView$$ExternalSyntheticLambda42);
        clipboardOverlayView.mClipboardCallbacks = clipboardOverlayController;
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda12 = new ClipboardOverlayController$$ExternalSyntheticLambda1(2);
        clipboardOverlayController$$ExternalSyntheticLambda12.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.withWindowAttached(clipboardOverlayController$$ExternalSyntheticLambda12);
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda13 = new ClipboardOverlayController$$ExternalSyntheticLambda1(3);
        clipboardOverlayController$$ExternalSyntheticLambda13.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        timeoutHandler.mOnTimeout = clipboardOverlayController$$ExternalSyntheticLambda13;
        ?? r0 = new BroadcastReceiver() { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                        }
                        break;
                    default:
                        if ("com.android.systemui.SCREENSHOT".equals(intent.getAction())) {
                            clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                        }
                        break;
                }
            }
        };
        clipboardOverlayController.mCloseDialogsReceiver = r0;
        broadcastDispatcher.registerReceiver(r0, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        ?? r02 = new BroadcastReceiver() { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i2) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                        }
                        break;
                    default:
                        if ("com.android.systemui.SCREENSHOT".equals(intent.getAction())) {
                            clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                        }
                        break;
                }
            }
        };
        clipboardOverlayController.mScreenshotReceiver = r02;
        broadcastDispatcher.registerReceiver(r02, new IntentFilter("com.android.systemui.SCREENSHOT"), null, null, 2, "com.android.systemui.permission.SELF");
        final ClipboardOverlayController$$ExternalSyntheticLambda4 clipboardOverlayController$$ExternalSyntheticLambda4 = new ClipboardOverlayController$$ExternalSyntheticLambda4();
        clipboardOverlayController$$ExternalSyntheticLambda4.f$0 = clipboardOverlayController;
        VarHandle.storeStoreFence();
        if (clipboardInputEventReceiver.inputMonitor != null || clipboardInputEventReceiver.inputEventReceiver != null) {
            Log.wtf("ClipboardInputEventReceiver", "monitorOutsideTouches called multiple times without disposal");
            InputMonitor inputMonitor = clipboardInputEventReceiver.inputMonitor;
            if (inputMonitor != null) {
                inputMonitor.dispose();
            }
            clipboardInputEventReceiver.inputMonitor = null;
            ClipboardInputEventReceiver$monitorOutsideTouches$1$1 clipboardInputEventReceiver$monitorOutsideTouches$1$1 = clipboardInputEventReceiver.inputEventReceiver;
            if (clipboardInputEventReceiver$monitorOutsideTouches$1$1 != null) {
                clipboardInputEventReceiver$monitorOutsideTouches$1$1.dispose();
            }
            clipboardInputEventReceiver.inputEventReceiver = null;
        }
        InputMonitor inputMonitorMonitorGestureInput = clipboardInputEventReceiver.inputManager.monitorGestureInput("clipboard overlay", 0);
        final InputChannel inputChannel = inputMonitorMonitorGestureInput.getInputChannel();
        final Looper mainLooper = Looper.getMainLooper();
        clipboardInputEventReceiver.inputEventReceiver = new InputEventReceiver(inputChannel, mainLooper) { // from class: com.android.systemui.clipboardoverlay.ClipboardInputEventReceiver$monitorOutsideTouches$1$1
            public final void onInputEvent(InputEvent inputEvent) {
                clipboardOverlayController$$ExternalSyntheticLambda4.invoke(inputEvent);
                finishInputEvent(inputEvent, true);
            }
        };
        clipboardInputEventReceiver.inputMonitor = inputMonitorMonitorGestureInput;
        Intent intent = new Intent("com.android.systemui.COPY");
        intent.setPackage(context.getPackageName());
        broadcastSender.sendBroadcast(intent);
        VarHandle.storeStoreFence();
        return clipboardOverlayController;
    }
}
