package com.android.systemui.keyevent;

import android.content.res.Resources;
import android.hardware.input.InputManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.statusbar.CommandQueue;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SysUIKeyGestureEventInitializer implements CoreStartable {
    public final CommandQueue commandQueue;
    public final InputManager inputManager;
    public final Resources resources;
    public final ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor;
    public final StatusBarTouchShadeDisplayPolicy shadeDisplayPolicy;

    public SysUIKeyGestureEventInitializer(Executor executor, Resources resources, InputManager inputManager, CommandQueue commandQueue, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor) {
        this.resources = resources;
        this.inputManager = inputManager;
        this.commandQueue = commandQueue;
        this.shadeDisplayPolicy = statusBarTouchShadeDisplayPolicy;
        this.screenCaptureKeyboardShortcutInteractor = screenCaptureKeyboardShortcutInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        if (!arrayList.isEmpty()) {
            InputManager inputManager = this.inputManager;
            SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 = new SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1();
            sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1.this$0 = this;
            VarHandle.storeStoreFence();
            inputManager.registerKeyGestureEventHandler(arrayList, sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1);
        }
        this.resources.getBoolean(R.bool.config_enableHideNotificationsShadeOnAllAppsKey);
    }
}
