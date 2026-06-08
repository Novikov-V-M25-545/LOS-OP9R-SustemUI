package com.android.systemui.shared.rotation;

import android.content.ContentResolver;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import com.android.internal.view.RotationPolicy;
import com.android.systemui.shared.rotation.RotationButtonController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ RotationButtonController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RotationButtonController rotationButtonController = this.f$0;
        rotationButtonController.mUiEventLogger.log(RotationButtonController.RotationButtonEvent.ROTATION_SUGGESTION_ACCEPTED);
        ContentResolver contentResolver = rotationButtonController.mContext.getContentResolver();
        int i = Settings.Secure.getInt(contentResolver, "num_rotation_suggestions_accepted", 0);
        if (i < 3) {
            Settings.Secure.putInt(contentResolver, "num_rotation_suggestions_accepted", i + 1);
        }
        Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(rotationButtonController.mContext);
        int i2 = rotationButtonController.mLastRotationSuggestion;
        if (boolIsRotationLocked != null) {
            rotationButtonController.mRotationPolicyWrapper.getClass();
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "RotationPolicyWrapperImpl#setRotationAtAngleIfAllowed");
            }
            try {
                RotationPolicy.setRotationAtAngleIfAllowed(i2, "RotationButtonController#onRotateSuggestionClick");
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }
        Log.i("RotationButtonController", "onRotateSuggestionClick() mLastRotationSuggestion=" + rotationButtonController.mLastRotationSuggestion);
        view.performHapticFeedback(1);
    }
}
