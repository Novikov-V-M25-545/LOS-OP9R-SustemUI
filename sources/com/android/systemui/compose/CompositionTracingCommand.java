package com.android.systemui.compose;

import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.io.PrintWriter;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CompositionTracingCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public OptionalSubCommand disable$delegate;
    public OptionalSubCommand enable$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CompositionTracingCommand.class, "enable", "getEnable()Lcom/android/systemui/compose/EnableCommand;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(CompositionTracingCommand.class, "disable", "getDisable()Lcom/android/systemui/compose/DisableCommand;", 0)};
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
        OptionalSubCommand optionalSubCommand = this.disable$delegate;
        OptionalSubCommand optionalSubCommand2 = this.enable$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        KProperty kProperty = kPropertyArr[0];
        boolean z = ((EnableCommand) optionalSubCommand2.getValue()) != null;
        KProperty kProperty2 = kPropertyArr[1];
        if (!(z ^ (((DisableCommand) optionalSubCommand.getValue()) != null))) {
            help(printWriter);
            return;
        }
        KProperty kProperty3 = kPropertyArr[0];
        EnableCommand enableCommand = (EnableCommand) optionalSubCommand2.getValue();
        if (enableCommand != null) {
            enableCommand.execute(printWriter);
        }
        KProperty kProperty4 = kPropertyArr[1];
        DisableCommand disableCommand = (DisableCommand) optionalSubCommand.getValue();
        if (disableCommand != null) {
            disableCommand.execute(printWriter);
        }
    }
}
