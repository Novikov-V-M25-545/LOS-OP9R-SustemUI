package com.android.systemui;

import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl$start$1$1;
import java.io.PrintWriter;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBarInsetsCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public OptionalSubCommand bottomMargin$delegate;
    public StatusBarContentInsetsProviderImpl$start$1$1 callback;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StatusBarInsetsCommand.class, "bottomMargin", "getBottomMargin()Lcom/android/systemui/BottomMarginCommand;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = this.callback.this$0;
        OptionalSubCommand optionalSubCommand = this.bottomMargin$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        BottomMarginCommand bottomMarginCommand = (BottomMarginCommand) optionalSubCommand.getValue();
        if (bottomMarginCommand != null) {
            Map map = BottomMarginCommand.ROTATION_DEGREES_TO_VALUE_MAPPING;
            SingleArgParamOptional singleArgParamOptional = bottomMarginCommand.rotationDegrees$delegate;
            KProperty[] kPropertyArr = BottomMarginCommand.$$delegatedProperties;
            Integer num = (Integer) map.get((Integer) singleArgParamOptional.getValue(bottomMarginCommand, kPropertyArr[0]));
            if (num == null) {
                BottomMarginCommand.Companion.getClass();
                printWriter.println("Rotation should be one of " + BottomMarginCommand.ROTATION_DEGREES_OPTIONS);
                return;
            }
            Float f = (Float) bottomMarginCommand.marginBottomDp$delegate.getValue(bottomMarginCommand, kPropertyArr[1]);
            if (f == null) {
                printWriter.println("Margin bottom not set.");
                return;
            }
            float fFloatValue = f.floatValue();
            statusBarContentInsetsProviderImpl.insetsCache.evictAll();
            statusBarContentInsetsProviderImpl.marginBottomOverrides.put(num, Integer.valueOf((int) (fFloatValue * statusBarContentInsetsProviderImpl.context.getResources().getDisplayMetrics().density)));
            statusBarContentInsetsProviderImpl.notifyInsetsChanged();
        }
    }
}
