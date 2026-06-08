package com.android.wm.shell.dagger;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleControllerImpl;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LetterboxModule_ProvideDelegateLetterboxTransitionObserverFactory implements Provider {
    public static DelegateLetterboxTransitionObserver provideDelegateLetterboxTransitionObserver(ShellInit shellInit, Transitions transitions, LetterboxLifecycleControllerImpl letterboxLifecycleControllerImpl, LetterboxLifecycleEventFactory letterboxLifecycleEventFactory) {
        DelegateLetterboxTransitionObserver delegateLetterboxTransitionObserver = new DelegateLetterboxTransitionObserver();
        delegateLetterboxTransitionObserver.transitions = transitions;
        delegateLetterboxTransitionObserver.letterboxLifecycleController = letterboxLifecycleControllerImpl;
        delegateLetterboxTransitionObserver.letterboxLifecycleEventFactory = letterboxLifecycleEventFactory;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"DelegateLetterboxTransitionObserver", "Initializing LetterboxTransitionObserver"});
        DelegateLetterboxTransitionObserver.AnonymousClass1 anonymousClass1 = new DelegateLetterboxTransitionObserver.AnonymousClass1();
        anonymousClass1.this$0 = delegateLetterboxTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, delegateLetterboxTransitionObserver);
        VarHandle.storeStoreFence();
        return delegateLetterboxTransitionObserver;
    }
}
