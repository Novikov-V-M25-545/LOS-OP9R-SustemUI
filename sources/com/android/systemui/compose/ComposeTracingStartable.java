package com.android.systemui.compose;

import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.commandline.CommandRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeTracingStartable implements CoreStartable {
    public final CommandRegistry commandRegistry;

    public ComposeTracingStartable(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.i("ComposeTracingStartable", "Set up Compose tracing command");
        this.commandRegistry.registerCommand("composition-tracing", new ComposeTracingStartable$$ExternalSyntheticLambda0());
    }
}
