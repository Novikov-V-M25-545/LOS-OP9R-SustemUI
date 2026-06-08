package com.android.systemui.log.echo;

import com.android.systemui.statusbar.commandline.Type;
import com.android.systemui.statusbar.commandline.ValueParserKt$parseInt$1;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LogcatEchoTrackerDebug$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LogcatEchoTrackerDebug f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LogcatEchoTrackerDebug logcatEchoTrackerDebug = this.f$0;
        LogcatEchoTrackerCommand logcatEchoTrackerCommand = new LogcatEchoTrackerCommand("echo", null);
        logcatEchoTrackerCommand.echoTracker = logcatEchoTrackerDebug;
        ValueParserKt$parseInt$1 valueParserKt$parseInt$1 = Type.String;
        logcatEchoTrackerCommand.buffer$delegate = logcatEchoTrackerCommand.param("buffer", "b", "Modifies the echo level of a buffer. Use the form <name>:<level>, e.g. 'Foo:V'. Valid levels are V,D,I,W,E, and -. The - level clears any pre-existing override.", valueParserKt$parseInt$1);
        logcatEchoTrackerCommand.tag$delegate = logcatEchoTrackerCommand.param("tag", "t", "Modifies the echo level of a tag. Use the form <name>:<level>, e.g. 'Foo:V'. Valid levels are V,D,I,W,E, and -. The - level clears any pre-existing override.", valueParserKt$parseInt$1);
        logcatEchoTrackerCommand.clearAll$delegate = logcatEchoTrackerCommand.flag("clear-all", null, "Removes all local echo level overrides");
        logcatEchoTrackerCommand.list$delegate = logcatEchoTrackerCommand.flag("list", null, "Lists all local echo level overrides");
        VarHandle.storeStoreFence();
        return logcatEchoTrackerCommand;
    }
}
