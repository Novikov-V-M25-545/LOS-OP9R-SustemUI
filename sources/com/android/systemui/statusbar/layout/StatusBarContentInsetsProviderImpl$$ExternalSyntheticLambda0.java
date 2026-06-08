package com.android.systemui.statusbar.layout;

import com.android.systemui.BottomMarginCommand;
import com.android.systemui.StatusBarInsetsCommand;
import com.android.systemui.statusbar.commandline.Type;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarContentInsetsProviderImpl f$0;

    public /* synthetic */ StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(statusBarContentInsetsProviderImpl.context.getResources().getBoolean(R.bool.config_enablePrivacyDot));
            default:
                StatusBarContentInsetsProviderImpl$start$1$1 statusBarContentInsetsProviderImpl$start$1$1 = new StatusBarContentInsetsProviderImpl$start$1$1();
                statusBarContentInsetsProviderImpl$start$1$1.this$0 = statusBarContentInsetsProviderImpl;
                VarHandle.storeStoreFence();
                StatusBarInsetsCommand statusBarInsetsCommand = new StatusBarInsetsCommand("status-bar-insets", null);
                statusBarInsetsCommand.callback = statusBarContentInsetsProviderImpl$start$1$1;
                BottomMarginCommand bottomMarginCommand = new BottomMarginCommand("bottom-margin", null);
                bottomMarginCommand.rotationDegrees$delegate = bottomMarginCommand.param("rotation", "r", "For which rotation the margin should be set. One of 0, 90, 180, 270", Type.Int);
                bottomMarginCommand.marginBottomDp$delegate = bottomMarginCommand.param("margin", "m", "Margin amount, in dp. Can be a fractional value, such as 10.5", Type.Float);
                VarHandle.storeStoreFence();
                statusBarInsetsCommand.bottomMargin$delegate = statusBarInsetsCommand.subCommand(bottomMarginCommand);
                VarHandle.storeStoreFence();
                return statusBarInsetsCommand;
        }
    }
}
