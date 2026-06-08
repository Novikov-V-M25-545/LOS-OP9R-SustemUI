package com.android.systemui.statusbar.commandline;

import java.io.PrintWriter;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommandRegistry$onShellCommand$task$1 implements Callable {
    public /* synthetic */ String[] $args;
    public /* synthetic */ Command $command;
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.$command.execute(this.$pw, ArraysKt.drop(1, this.$args));
        return Unit.INSTANCE;
    }
}
