package com.android.systemui.globalactions;

import android.R;
import android.content.Context;
import android.nearby.NearbyManager;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShutdownUi {
    public Context mContext;
    public NearbyManager mNearbyManager;

    public String getReasonMessage(String str, boolean z) {
        if (str != null && str.startsWith("recovery-update")) {
            return this.mContext.getString(R.string.resolver_personal_tab_accessibility);
        }
        if (str == null || z || !str.equals("recovery")) {
            return null;
        }
        return this.mContext.getString(R.string.resolver_cross_profile_blocked);
    }

    public int getRebootMessage(boolean z, String str, boolean z2) {
        return (str == null || !str.startsWith("recovery-update")) ? (str == null || z2 || !str.equals("recovery")) ? (str == null || !str.equals("recovery")) ? (str == null || !str.equals("bootloader")) ? (str == null || !str.equals("download")) ? (str == null || !str.equals("fastboot")) ? z ? com.android.wm.shell.R.string.global_action_restart_progress : R.string.ssl_ca_cert_noti_managed : com.android.wm.shell.R.string.global_action_restart_fastboot_progress : com.android.wm.shell.R.string.global_action_restart_download_progress : com.android.wm.shell.R.string.global_action_restart_bootloader_progress : com.android.wm.shell.R.string.global_action_restart_recovery_progress : com.android.wm.shell.R.string.global_action_restart_progress : R.string.resolver_personal_tab;
    }

    public int getShutdownDialogContent(boolean z) {
        int poweredOffFindingMode = this.mNearbyManager.getPoweredOffFindingMode();
        if (poweredOffFindingMode != 1 && poweredOffFindingMode != 0) {
            if (poweredOffFindingMode == 2) {
                return z ? R.layout.side_fps_toast : com.android.wm.shell.R.layout.shutdown_dialog_finder_active;
            }
            RecordingInputConnection$$ExternalSyntheticOutline0.m(poweredOffFindingMode, "Unexpected value for finder active: ", "ShutdownUi");
        }
        return R.layout.side_fps_toast;
    }
}
