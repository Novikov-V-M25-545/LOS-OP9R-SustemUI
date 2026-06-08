package com.android.systemui.keyevent;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.util.Slog;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 implements InputManager.KeyGestureEventHandler {
    public /* synthetic */ SysUIKeyGestureEventInitializer this$0;

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        int keyGestureType = keyGestureEvent.getKeyGestureType();
        if (keyGestureType == 8) {
            StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy = this.this$0.shadeDisplayPolicy;
            statusBarTouchShadeDisplayPolicy.onKeyboardShortcut((ShadeExpandedStateInteractor$ShadeElement) statusBarTouchShadeDisplayPolicy.notificationElement.get());
            this.this$0.commandQueue.toggleNotificationsPanel();
        } else if (keyGestureType == 79) {
            StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy2 = this.this$0.shadeDisplayPolicy;
            statusBarTouchShadeDisplayPolicy2.onKeyboardShortcut((ShadeExpandedStateInteractor$ShadeElement) statusBarTouchShadeDisplayPolicy2.qsShadeElement.get());
            this.this$0.commandQueue.toggleQuickSettingsPanel();
        } else {
            if (keyGestureType == 83) {
                this.this$0.screenCaptureKeyboardShortcutInteractor.getClass();
                return;
            }
            Slog.w("KeyGestureEventInitializer", "Unsupported key gesture event handler: " + keyGestureEvent.getKeyGestureType());
        }
    }
}
