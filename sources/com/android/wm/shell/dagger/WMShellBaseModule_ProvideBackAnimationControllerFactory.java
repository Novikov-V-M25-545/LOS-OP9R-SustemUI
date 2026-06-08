package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.back.BackAnimationBackground;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideBackAnimationControllerFactory implements Provider {
    public static Optional provideBackAnimationController(Context context, ShellInit shellInit, ShellController shellController, ShellExecutor shellExecutor, BackAnimationBackground backAnimationBackground, Optional optional, ShellCommandHandler shellCommandHandler, Transitions transitions, Handler handler) {
        WMShellBaseModule$$ExternalSyntheticLambda8 wMShellBaseModule$$ExternalSyntheticLambda8 = new WMShellBaseModule$$ExternalSyntheticLambda8();
        wMShellBaseModule$$ExternalSyntheticLambda8.f$0 = shellInit;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$1 = shellController;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$2 = shellExecutor;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$3 = context;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$4 = backAnimationBackground;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$5 = shellCommandHandler;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$6 = transitions;
        wMShellBaseModule$$ExternalSyntheticLambda8.f$7 = handler;
        VarHandle.storeStoreFence();
        Optional map = optional.map(wMShellBaseModule$$ExternalSyntheticLambda8);
        map.getClass();
        return map;
    }
}
