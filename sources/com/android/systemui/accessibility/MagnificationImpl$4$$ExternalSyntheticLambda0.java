package com.android.systemui.accessibility;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationImpl.AnonymousClass3 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ MagnificationImpl$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MagnificationImpl.AnonymousClass3 anonymousClass3 = this.f$0;
                int i = this.f$1;
                boolean z = this.f$2;
                MagnificationImpl magnificationImpl = anonymousClass3.this$0;
                AccessibilityLogger accessibilityLogger = magnificationImpl.mA11yLogger;
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationImpl.mWindowMagnificationControllerSupplier.get(i);
                if (windowMagnificationController != null) {
                    windowMagnificationController.mSettingsPanelVisibility = z;
                    if (windowMagnificationController.isActivated()) {
                        windowMagnificationController.mDragView.setBackground(windowMagnificationController.mContext.getResources().getDrawable(z ? R.drawable.accessibility_window_magnification_drag_handle_background_change_inset : R.drawable.accessibility_window_magnification_drag_handle_background_inset));
                        windowMagnificationController.mDragView.setColorFilter(new PorterDuffColorFilter(windowMagnificationController.mContext.getColor(z ? R.color.magnification_border_color : R.color.magnification_drag_handle_stroke), PorterDuff.Mode.SRC_ATOP));
                    }
                    if (!z) {
                        accessibilityLogger.uiEventLogger.log(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_CLOSED);
                    } else {
                        accessibilityLogger.uiEventLogger.logWithPosition(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_OPENED, 0, (String) null, windowMagnificationController.isActivated() ? 2 : 1);
                    }
                }
                break;
            case 1:
                MagnificationImpl.AnonymousClass3 anonymousClass32 = this.f$0;
                int i2 = this.f$1;
                boolean z2 = this.f$2;
                WindowMagnificationController windowMagnificationController2 = (WindowMagnificationController) anonymousClass32.this$0.mWindowMagnificationControllerSupplier.get(i2);
                if (windowMagnificationController2 != null) {
                    windowMagnificationController2.mAllowMagnifyKeyboard = z2;
                }
                break;
            case 2:
                MagnificationImpl.AnonymousClass3 anonymousClass33 = this.f$0;
                int i3 = this.f$1;
                boolean z3 = this.f$2;
                WindowMagnificationController windowMagnificationController3 = (WindowMagnificationController) anonymousClass33.this$0.mWindowMagnificationControllerSupplier.get(i3);
                if (windowMagnificationController3 != null) {
                    windowMagnificationController3.mAllowMagnifyTyping = z3;
                }
                break;
            default:
                MagnificationImpl.AnonymousClass3 anonymousClass34 = this.f$0;
                int i4 = this.f$1;
                boolean z4 = this.f$2;
                WindowMagnificationController windowMagnificationController4 = (WindowMagnificationController) anonymousClass34.this$0.mWindowMagnificationControllerSupplier.get(i4);
                if (windowMagnificationController4 != null) {
                    windowMagnificationController4.mAllowDiagonalScrolling = z4;
                }
                break;
        }
    }
}
