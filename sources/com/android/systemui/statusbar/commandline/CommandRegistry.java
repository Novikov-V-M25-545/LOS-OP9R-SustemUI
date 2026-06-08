package com.android.systemui.statusbar.commandline;

import android.content.Context;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommandRegistry {
    public final Map commandMap = new LinkedHashMap();
    public final Context context;
    public boolean initialized;
    public final Executor mainExecutor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.commandline.CommandRegistry$onShellCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FutureTask $task;

        @Override // java.lang.Runnable
        public final void run() {
            this.$task.run();
        }
    }

    public CommandRegistry(Context context, Executor executor) {
        this.context = context;
        this.mainExecutor = executor;
    }

    public final void help(PrintWriter printWriter) {
        printWriter.println("Usage: adb shell cmd statusbar <command>");
        printWriter.println("  known commands:");
        Iterator it = this.commandMap.keySet().iterator();
        while (it.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "   ", (String) it.next());
        }
    }

    public final void onShellCommand(PrintWriter printWriter, String[] strArr) throws ExecutionException, InterruptedException {
        if (!this.initialized) {
            this.initialized = true;
            CommandRegistry$$ExternalSyntheticLambda0 commandRegistry$$ExternalSyntheticLambda0 = new CommandRegistry$$ExternalSyntheticLambda0();
            commandRegistry$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            registerCommand("prefs", commandRegistry$$ExternalSyntheticLambda0);
        }
        if (strArr.length == 0) {
            help(printWriter);
            return;
        }
        CommandWrapper commandWrapper = (CommandWrapper) this.commandMap.get(strArr[0]);
        if (commandWrapper == null) {
            help(printWriter);
            return;
        }
        Command command = (Command) commandWrapper.commandFactory.invoke();
        CommandRegistry$onShellCommand$task$1 commandRegistry$onShellCommand$task$1 = new CommandRegistry$onShellCommand$task$1();
        commandRegistry$onShellCommand$task$1.$command = command;
        commandRegistry$onShellCommand$task$1.$pw = printWriter;
        commandRegistry$onShellCommand$task$1.$args = strArr;
        VarHandle.storeStoreFence();
        FutureTask futureTask = new FutureTask(commandRegistry$onShellCommand$task$1);
        Executor executor = commandWrapper.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$task = futureTask;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        futureTask.get();
    }

    public final synchronized void registerCommand(String str, Function0 function0, Executor executor) {
        if (this.commandMap.get(str) != null) {
            throw new IllegalStateException("A command is already registered for (" + str + ")");
        }
        Map map = this.commandMap;
        CommandWrapper commandWrapper = new CommandWrapper();
        commandWrapper.commandFactory = function0;
        commandWrapper.executor = executor;
        VarHandle.storeStoreFence();
        map.put(str, commandWrapper);
    }

    public final synchronized void registerCommand(String str, Function0 function0) {
        registerCommand(str, function0, this.mainExecutor);
    }
}
