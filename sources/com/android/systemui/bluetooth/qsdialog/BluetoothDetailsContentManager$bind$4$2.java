package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentManager$bind$4$2 extends View.AccessibilityDelegate {
    public final /* synthetic */ Object $contentView;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BluetoothDetailsContentManager$bind$4$2(int i, Object obj) {
        this.$r8$classId = i;
        this.$contentView = obj;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.$r8$classId) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), ((View) this.$contentView).getContext().getString(R.string.quick_settings_bluetooth_audio_sharing_button_accessibility)));
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), ((DeviceItem) this.$contentView).actionAccessibilityLabel));
                break;
        }
    }
}
