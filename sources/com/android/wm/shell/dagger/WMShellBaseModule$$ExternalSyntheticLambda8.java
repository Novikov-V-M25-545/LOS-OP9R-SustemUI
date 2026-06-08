package com.android.wm.shell.dagger;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.back.BackAnimationBackground;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.back.ShellBackAnimationRegistry;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda8 implements Function {
    public /* synthetic */ ShellInit f$0;
    public /* synthetic */ ShellController f$1;
    public /* synthetic */ ShellExecutor f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ BackAnimationBackground f$4;
    public /* synthetic */ ShellCommandHandler f$5;
    public /* synthetic */ Transitions f$6;
    public /* synthetic */ Handler f$7;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ShellInit shellInit = this.f$0;
        ShellController shellController = this.f$1;
        ShellExecutor shellExecutor = this.f$2;
        Context context = this.f$3;
        BackAnimationBackground backAnimationBackground = this.f$4;
        ShellCommandHandler shellCommandHandler = this.f$5;
        Transitions transitions = this.f$6;
        Handler handler = this.f$7;
        return new BackAnimationController(shellInit, shellController, shellExecutor, ActivityTaskManager.getService(), context, backAnimationBackground, (ShellBackAnimationRegistry) obj, shellCommandHandler, transitions, handler);
    }
}
