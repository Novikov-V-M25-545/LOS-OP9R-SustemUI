package com.android.systemui.mediaprojection.permission;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.RemoteException;
import android.util.Log;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.wm.shell.R;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMediaProjectionPermissionDialogDelegate implements DialogDelegate {
    public final String appName;
    public TextView cancelButton;
    public BaseMediaProjectionPermissionContentManager contentManager;
    public final int defaultSelectedMode;
    public AlertDialog dialog;
    public final Integer dialogIconDrawable;
    public final Integer dialogIconTint;
    public TextView dialogTitle;
    public final int hostUid;
    public final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    public final List screenShareOptions;

    public BaseMediaProjectionPermissionDialogDelegate(List list, String str, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, Integer num, Integer num2, int i2) {
        this.screenShareOptions = list;
        this.appName = str;
        this.hostUid = i;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.dialogIconDrawable = num;
        this.dialogIconTint = num2;
        this.defaultSelectedMode = i2;
    }

    public BaseMediaProjectionPermissionContentManager createContentManager() {
        return new BaseMediaProjectionPermissionContentManager(this.screenShareOptions, this.appName, this.hostUid, this.mediaProjectionMetricsLogger, this.defaultSelectedMode);
    }

    public void onCreate(AlertDialog alertDialog) {
        this.dialog = alertDialog;
        Window window = alertDialog.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
        }
        Window window2 = alertDialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        alertDialog.setContentView(R.layout.screen_share_dialog);
        this.dialogTitle = (TextView) alertDialog.requireViewById(R.id.screen_share_dialog_title);
        this.cancelButton = (TextView) alertDialog.requireViewById(android.R.id.button2);
        AlertDialog alertDialog2 = this.dialog;
        if (alertDialog2 == null) {
            alertDialog2 = null;
        }
        ImageView imageView = (ImageView) alertDialog2.requireViewById(R.id.screen_share_dialog_icon);
        Integer num = this.dialogIconTint;
        if (num != null) {
            AlertDialog alertDialog3 = this.dialog;
            if (alertDialog3 == null) {
                alertDialog3 = null;
            }
            imageView.setColorFilter(alertDialog3.getContext().getColor(num.intValue()));
        }
        Integer num2 = this.dialogIconDrawable;
        if (num2 != null) {
            AlertDialog alertDialog4 = this.dialog;
            if (alertDialog4 == null) {
                alertDialog4 = null;
            }
            imageView.setImageDrawable(alertDialog4.getContext().getDrawable(num2.intValue()));
        }
        if (this.contentManager == null) {
            this.contentManager = createContentManager();
        }
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.contentManager;
        (baseMediaProjectionPermissionContentManager != null ? baseMediaProjectionPermissionContentManager : null).bind(alertDialog.requireViewById(R.id.screen_share_permission_dialog));
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.contentManager;
        if (baseMediaProjectionPermissionContentManager == null) {
            baseMediaProjectionPermissionContentManager = null;
        }
        if (baseMediaProjectionPermissionContentManager.shouldLogCancel) {
            MediaProjectionMetricsLogger mediaProjectionMetricsLogger = baseMediaProjectionPermissionContentManager.mediaProjectionMetricsLogger;
            int i = baseMediaProjectionPermissionContentManager.hostUid;
            mediaProjectionMetricsLogger.getClass();
            try {
                mediaProjectionMetricsLogger.service.notifyPermissionRequestCancelled(i);
            } catch (RemoteException e) {
                Log.e("MediaProjectionMetricsLogger", "Error notifying server of projection cancelled", e);
            }
            baseMediaProjectionPermissionContentManager.shouldLogCancel = false;
        }
    }

    public final void setDialogTitle(int i) {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null) {
            alertDialog = null;
        }
        String string = alertDialog.getContext().getString(i, this.appName);
        TextView textView = this.dialogTitle;
        (textView != null ? textView : null).setText(string);
    }

    public BaseMediaProjectionPermissionDialogDelegate(List list, String str, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, Integer num) {
        this(list, str, i, mediaProjectionMetricsLogger, num, null, ((ScreenShareOption) CollectionsKt.first(list)).mode);
    }
}
