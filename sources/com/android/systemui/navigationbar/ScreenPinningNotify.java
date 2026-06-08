package com.android.systemui.navigationbar;

import android.content.Context;
import android.os.SystemClock;
import android.util.Slog;
import android.widget.Toast;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenPinningNotify {
    public final Context mContext;
    public long mLastShowToastTime;
    public Toast mLastToast;

    public ScreenPinningNotify(Context context) {
        this.mContext = context;
    }

    public final Toast makeAllUserToastAndShow(int i) {
        Context context = this.mContext;
        Toast toastMakeText = Toast.makeText(context, context.getString(i), 1);
        toastMakeText.show();
        return toastMakeText;
    }

    public final void showEscapeToast(boolean z, boolean z2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mLastShowToastTime < 1000) {
            Slog.i("ScreenPinningNotify", "Ignore toast since it is requested in very short interval.");
            return;
        }
        Toast toast = this.mLastToast;
        if (toast != null) {
            toast.cancel();
        }
        this.mLastToast = makeAllUserToastAndShow(z ? R.string.screen_pinning_toast_gesture_nav : z2 ? R.string.screen_pinning_toast : R.string.screen_pinning_toast_recents_invisible);
        this.mLastShowToastTime = jElapsedRealtime;
    }
}
