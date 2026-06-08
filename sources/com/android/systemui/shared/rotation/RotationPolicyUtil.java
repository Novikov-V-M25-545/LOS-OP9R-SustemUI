package com.android.systemui.shared.rotation;

import android.content.Context;
import android.util.Log;
import com.android.internal.view.RotationPolicy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RotationPolicyUtil {
    public static final Boolean isRotationLocked(Context context) {
        try {
            return Boolean.valueOf(RotationPolicy.isRotationLocked(context));
        } catch (SecurityException e) {
            Log.e("RotationPolicy", "Failed to get isRotationLocked", e);
            return null;
        }
    }
}
