package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceEntryIconView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int integer;
        int i = this.$r8$classId;
        DeviceEntryIconView deviceEntryIconView = this.f$0;
        switch (i) {
            case 0:
                integer = deviceEntryIconView.getResources().getInteger(R.integer.config_udfpsDeviceEntryIconLongPress);
                break;
            default:
                integer = deviceEntryIconView.getResources().getInteger(R.integer.config_lockIconLongPress);
                break;
        }
        return Long.valueOf(integer);
    }
}
