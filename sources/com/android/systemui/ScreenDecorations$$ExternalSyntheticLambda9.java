package com.android.systemui;

import com.android.systemui.decor.RoundedCornerSubCommand;
import com.android.systemui.decor.ScreenDecorCommand;
import com.android.systemui.decor.ScreenDecorCommand$special$$inlined$map$1;
import com.android.systemui.statusbar.commandline.Type;
import com.android.systemui.statusbar.commandline.ValueParserKt$parseInt$1;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ ScreenDecorations f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenDecorations$$ExternalSyntheticLambda4 screenDecorations$$ExternalSyntheticLambda4 = this.f$0.mScreenDecorCommandCallback;
        ScreenDecorCommand screenDecorCommand = new ScreenDecorCommand("screen-decor", null);
        screenDecorCommand.callback = screenDecorations$$ExternalSyntheticLambda4;
        screenDecorCommand.debug$delegate = screenDecorCommand.param("debug", null, "Enter or exits debug mode. Effectively makes the corners visible and allows for overriding the path data for the anti-aliasing corner paths and display cutout.", Type.Boolean);
        ValueParserKt$parseInt$1 valueParserKt$parseInt$1 = Type.String;
        ScreenDecorCommand$special$$inlined$map$1 screenDecorCommand$special$$inlined$map$1 = new ScreenDecorCommand$special$$inlined$map$1();
        screenDecorCommand$special$$inlined$map$1.$this_map = valueParserKt$parseInt$1;
        VarHandle.storeStoreFence();
        screenDecorCommand.color$delegate = screenDecorCommand.param("color", "c", "Set a specific color for the debug assets. See Color#parseString() for accepted inputs.", screenDecorCommand$special$$inlined$map$1);
        screenDecorCommand.roundedTop$delegate = screenDecorCommand.subCommand(new RoundedCornerSubCommand("rounded-top"));
        screenDecorCommand.roundedBottom$delegate = screenDecorCommand.subCommand(new RoundedCornerSubCommand("rounded-bottom"));
        screenDecorCommand.faceAuthScreen$delegate = screenDecorCommand.param("faceAuthScreen", null, "Specify a screen to show face auth animation. 0:outer(default screen), 1:inner", Type.Int);
        VarHandle.storeStoreFence();
        return screenDecorCommand;
    }
}
