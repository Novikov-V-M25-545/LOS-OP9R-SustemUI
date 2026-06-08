package com.android.wm.shell.splitscreen;

import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ SplitScreenController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        SplitScreenController splitScreenController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        splitScreenController.getClass();
        printWriter.println(str + "SplitScreenController");
        StageCoordinator stageCoordinator = splitScreenController.mStageCoordinator;
        if (stageCoordinator != null) {
            stageCoordinator.dump$1(str, printWriter);
        }
    }
}
