package com.android.systemui.accessibility;

import android.widget.CompoundButton;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationSettingsController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationSettings f$0;

    public /* synthetic */ WindowMagnificationSettings$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.$r8$classId;
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        switch (i) {
            case 0:
                windowMagnificationSettings.mSecureSettings.putIntForUser(z ? 1 : 0, "accessibility_allow_diagonal_scrolling", -2);
                MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) windowMagnificationSettings.mCallback).this$0;
                MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
                int i2 = magnificationSettingsController.mDisplayId;
                MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
                MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
                MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(3);
                magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
                magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i2;
                magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
                VarHandle.storeStoreFence();
                anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
                break;
            case 1:
                windowMagnificationSettings.mSecureSettings.putIntForUser(z ? 1 : 0, "accessibility_magnification_follow_typing_enabled", -2);
                MagnificationSettingsController magnificationSettingsController2 = ((MagnificationSettingsController.AnonymousClass1) windowMagnificationSettings.mCallback).this$0;
                MagnificationSettingsController.Callback callback2 = magnificationSettingsController2.mSettingsControllerCallback;
                int i3 = magnificationSettingsController2.mDisplayId;
                MagnificationImpl.AnonymousClass3 anonymousClass32 = (MagnificationImpl.AnonymousClass3) callback2;
                MagnificationImpl magnificationImpl = anonymousClass32.this$0;
                MagnificationImpl.AnonymousClass1 anonymousClass12 = magnificationImpl.mHandler;
                MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda02 = new MagnificationImpl$4$$ExternalSyntheticLambda0(2);
                magnificationImpl$4$$ExternalSyntheticLambda02.f$0 = anonymousClass32;
                magnificationImpl$4$$ExternalSyntheticLambda02.f$1 = i3;
                magnificationImpl$4$$ExternalSyntheticLambda02.f$2 = z;
                VarHandle.storeStoreFence();
                anonymousClass12.post(magnificationImpl$4$$ExternalSyntheticLambda02);
                magnificationImpl.mA11yLogger.uiEventLogger.log(z ? AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_ENABLED : AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_DISABLED);
                break;
            default:
                windowMagnificationSettings.mSecureSettings.putIntForUser(z ? 1 : 0, "accessibility_magnification_magnify_nav_and_ime", -2);
                MagnificationSettingsController magnificationSettingsController3 = ((MagnificationSettingsController.AnonymousClass1) windowMagnificationSettings.mCallback).this$0;
                MagnificationSettingsController.Callback callback3 = magnificationSettingsController3.mSettingsControllerCallback;
                int i4 = magnificationSettingsController3.mDisplayId;
                MagnificationImpl.AnonymousClass3 anonymousClass33 = (MagnificationImpl.AnonymousClass3) callback3;
                MagnificationImpl magnificationImpl2 = anonymousClass33.this$0;
                MagnificationImpl.AnonymousClass1 anonymousClass13 = magnificationImpl2.mHandler;
                MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda03 = new MagnificationImpl$4$$ExternalSyntheticLambda0(1);
                magnificationImpl$4$$ExternalSyntheticLambda03.f$0 = anonymousClass33;
                magnificationImpl$4$$ExternalSyntheticLambda03.f$1 = i4;
                magnificationImpl$4$$ExternalSyntheticLambda03.f$2 = z;
                VarHandle.storeStoreFence();
                anonymousClass13.post(magnificationImpl$4$$ExternalSyntheticLambda03);
                magnificationImpl2.mA11yLogger.uiEventLogger.log(z ? AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_ENABLED : AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_DISABLED);
                break;
        }
    }
}
