package com.android.systemui.camera;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CameraIntents$Companion {
    public static String getOverrideCameraPackage(int i, Context context) {
        String string = context.getResources().getString(R.string.config_cameraGesturePackage);
        string.getClass();
        try {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if (context.getPackageManager().getApplicationInfoAsUser(string, 0, i).enabled) {
                return string;
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("CameraIntents", "Missing cameraGesturePackage ".concat(string), e);
            return null;
        }
    }
}
