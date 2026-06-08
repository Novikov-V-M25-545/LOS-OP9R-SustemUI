package com.android.systemui.keyguard.data.repository;

import android.content.res.Resources;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardBypassRepository$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Resources f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Resources resources = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(resources.getInteger(R.integer.config_face_unlock_bypass_override));
            default:
                DevicePosture.Companion companion = DevicePosture.Companion;
                int integer = resources.getInteger(R.integer.config_face_auth_supported_posture);
                companion.getClass();
                return DevicePosture.Companion.toPosture(integer);
        }
    }
}
