package com.android.wm.shell.sysui;

import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$$ExternalSyntheticLambda0 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShellController f$0;

    public /* synthetic */ ShellController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ShellController shellController = this.f$0;
        switch (i) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2(2);
                shellController$$ExternalSyntheticLambda2.f$0 = shellController;
                VarHandle.storeStoreFence();
                ((Executor) obj2).execute(shellController$$ExternalSyntheticLambda2);
                return;
            default:
                PrintWriter printWriter = (PrintWriter) obj;
                String str = (String) obj2;
                shellController.getClass();
                String str2 = str + "  ";
                printWriter.println(str + "ShellController");
                printWriter.println(str2 + "mUserId=" + shellController.mUserId);
                printWriter.println(str2 + "mProfiles=" + shellController.mProfiles);
                printWriter.println(str2 + "mConfigChangeListeners=" + shellController.mConfigChangeListeners.size());
                printWriter.println(str2 + "mLastConfiguration=" + shellController.mLastConfiguration);
                printWriter.println(str2 + "mKeyguardChangeListeners=" + shellController.mKeyguardChangeListeners.size());
                printWriter.println(str2 + "mUserChangeListeners=" + shellController.mUserChangeListeners.size());
                if (shellController.mExternalInterfaces.isEmpty()) {
                    return;
                }
                printWriter.println(str2.concat("mExternalInterfaces={"));
                for (String str3 : shellController.mExternalInterfaces.keySet()) {
                    printWriter.println(str2 + "\t" + str3 + ": " + shellController.mExternalInterfaces.get(str3));
                }
                printWriter.println(str2.concat("}"));
                return;
        }
    }
}
