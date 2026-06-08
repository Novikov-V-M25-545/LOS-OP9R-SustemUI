package com.android.wm.shell.windowdecor.common;

import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowDecorTaskResourceLoaderImpl$onInit$1 implements BiConsumer {
    public /* synthetic */ WindowDecorTaskResourceLoaderImpl $tmp0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = this.$tmp0;
        windowDecorTaskResourceLoaderImpl.getClass();
        String str2 = str + "  ";
        printWriter.println(str + "AppResourceProvider");
        printWriter.println(str2 + "appResourceCache=" + windowDecorTaskResourceLoaderImpl.taskToResourceCache);
        printWriter.println(str2 + "existingTasks=" + windowDecorTaskResourceLoaderImpl.existingTasks);
    }
}
