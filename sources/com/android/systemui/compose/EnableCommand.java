package com.android.systemui.compose;

import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EnableCommand extends ParseableCommand {
    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
        Log.i("ComposeTracingStartable", "Enabled Composition tracing");
        printWriter.println("Enabled Composition tracing");
        Composer.Companion companion = Composer.Companion;
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = new EnableCommand$enableCompositionTracing$1();
        companion.getClass();
        ComposerKt.compositionTracer = enableCommand$enableCompositionTracing$1;
    }
}
