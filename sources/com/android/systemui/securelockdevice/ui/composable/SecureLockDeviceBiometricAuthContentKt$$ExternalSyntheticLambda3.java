package com.android.systemui.securelockdevice.ui.composable;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.biometrics.ui.PromptIconState;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MutableState) obj2).setValue((LayoutCoordinates) obj);
                return unit;
            case 1:
                UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay((Context) obj, null, 2, null);
                udfpsAccessibilityOverlay.setId(R.id.udfps_accessibility_overlay);
                UdfpsAccessibilityOverlayBinder.bind(udfpsAccessibilityOverlay, (AlternateBouncerUdfpsAccessibilityOverlayViewModel) obj2);
                return udfpsAccessibilityOverlay;
            default:
                ((ReusableGraphicsLayerScope) obj).setRotationZ(((PromptIconState) obj2).rotation);
                return unit;
        }
    }
}
