package com.android.systemui.accessibility.fontscaling;

import android.widget.Button;
import android.widget.TextView;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontScalingDialogDelegate$changeFontSize$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FontScalingDialogDelegate this$0;

    public /* synthetic */ FontScalingDialogDelegate$changeFontSize$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FontScalingDialogDelegate fontScalingDialogDelegate = this.this$0;
                SecureSettings secureSettings = fontScalingDialogDelegate.secureSettings;
                UserTrackerImpl userTrackerImpl = (UserTrackerImpl) fontScalingDialogDelegate.userTracker;
                SecureSettingsImpl secureSettingsImpl = (SecureSettingsImpl) secureSettings;
                if (!Intrinsics.areEqual(secureSettingsImpl.getStringForUser(userTrackerImpl.getUserId(), "accessibility_font_scaling_has_been_changed"), "1")) {
                    secureSettingsImpl.putStringForUser(userTrackerImpl.getUserId(), "accessibility_font_scaling_has_been_changed", "1");
                }
                break;
            case 1:
                TextView textView = this.this$0.title;
                if (textView == null) {
                    textView = null;
                }
                textView.setTextAppearance(R.style.TextAppearance_Dialog_Title);
                Button button = this.this$0.doneButton;
                if (button == null) {
                    button = null;
                }
                button.setTextAppearance(R.style.Widget_Dialog_Button);
                Button button2 = this.this$0.doneButton;
                (button2 != null ? button2 : null).setEnabled(true);
                break;
            case 2:
                Button button3 = this.this$0.doneButton;
                (button3 != null ? button3 : null).setEnabled(true);
                break;
            default:
                FontScalingDialogDelegate fontScalingDialogDelegate2 = this.this$0;
                if (!fontScalingDialogDelegate2.systemSettings.putStringForUser(((UserTrackerImpl) fontScalingDialogDelegate2.userTracker).getUserId(), "font_scale", fontScalingDialogDelegate2.strEntryValues[fontScalingDialogDelegate2.lastProgress.get()])) {
                    TextView textView2 = fontScalingDialogDelegate2.title;
                    TextView textView3 = textView2 != null ? textView2 : null;
                    FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(2);
                    fontScalingDialogDelegate$changeFontSize$1.this$0 = fontScalingDialogDelegate2;
                    VarHandle.storeStoreFence();
                    textView3.post(fontScalingDialogDelegate$changeFontSize$1);
                }
                break;
        }
    }
}
