package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.startingsurface.phone.PhoneStartingWindowTypeAlgorithm;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideStartingWindowControllerFactory implements Provider {
    public static StartingWindowController provideStartingWindowController(Context context, ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, PhoneStartingWindowTypeAlgorithm phoneStartingWindowTypeAlgorithm, IconProvider iconProvider, TransactionPool transactionPool, ShellExecutor shellExecutor2, Transitions transitions) {
        return new StartingWindowController(context, shellInit, shellController, shellTaskOrganizer, shellExecutor, phoneStartingWindowTypeAlgorithm, iconProvider, transactionPool, shellExecutor2, transitions);
    }
}
