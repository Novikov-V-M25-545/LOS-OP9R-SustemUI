package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$addListener$1;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Optional f$0;
    public /* synthetic */ AppHandlesViewModel$_appHandleBounds$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Optional optional = this.f$0;
        AppHandlesViewModel$_appHandleBounds$1$listener$1 appHandlesViewModel$_appHandleBounds$1$listener$1 = this.f$1;
        AppHandleNotifier appHandleNotifier = ((AppHandleNotifier.AppHandlesImpl) optional.get()).this$0;
        ShellExecutor shellExecutor = appHandleNotifier.shellExecutor;
        AppHandleNotifier$addListener$1 appHandleNotifier$addListener$1 = new AppHandleNotifier$addListener$1(2);
        appHandleNotifier$addListener$1.$handlesToNotify = appHandleNotifier;
        appHandleNotifier$addListener$1.$listener = appHandlesViewModel$_appHandleBounds$1$listener$1;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(appHandleNotifier$addListener$1);
        return Unit.INSTANCE;
    }
}
