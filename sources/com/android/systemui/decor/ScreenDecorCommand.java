package com.android.systemui.decor;

import com.android.systemui.ScreenDecorations$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import java.io.PrintWriter;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenDecorCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public ScreenDecorations$$ExternalSyntheticLambda4 callback;
    public SingleArgParamOptional color$delegate;
    public SingleArgParamOptional debug$delegate;
    public SingleArgParamOptional faceAuthScreen$delegate;
    public OptionalSubCommand roundedBottom$delegate;
    public OptionalSubCommand roundedTop$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScreenDecorCommand.class, "debug", "getDebug()Ljava/lang/Boolean;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(ScreenDecorCommand.class, "color", "getColor()Ljava/lang/Integer;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "roundedTop", "getRoundedTop()Lcom/android/systemui/decor/RoundedCornerSubCommand;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "roundedBottom", "getRoundedBottom()Lcom/android/systemui/decor/RoundedCornerSubCommand;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "faceAuthScreen", "getFaceAuthScreen()Ljava/lang/Integer;", 0)};
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
        this.callback.onExecute(this);
    }

    public final Integer getColor() {
        return (Integer) this.color$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final String toString() {
        SingleArgParamOptional singleArgParamOptional = this.debug$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        Boolean bool = (Boolean) singleArgParamOptional.getValue(this, kPropertyArr[0]);
        Integer color = getColor();
        Integer num = (Integer) this.faceAuthScreen$delegate.getValue(this, kPropertyArr[4]);
        OptionalSubCommand optionalSubCommand = this.roundedTop$delegate;
        KProperty kProperty = kPropertyArr[2];
        RoundedCornerSubCommand roundedCornerSubCommand = (RoundedCornerSubCommand) optionalSubCommand.getValue();
        OptionalSubCommand optionalSubCommand2 = this.roundedBottom$delegate;
        KProperty kProperty2 = kPropertyArr[3];
        return "ScreenDecorCommand(debug=" + bool + ", color=" + color + ", faceAuthScreen=" + num + ", roundedTop=" + roundedCornerSubCommand + ", roundedBottom=" + ((RoundedCornerSubCommand) optionalSubCommand2.getValue()) + ")";
    }
}
