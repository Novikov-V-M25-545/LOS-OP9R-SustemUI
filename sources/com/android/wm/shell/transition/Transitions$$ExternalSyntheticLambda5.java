package com.android.wm.shell.transition;

import com.android.wm.shell.transition.Transitions;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda5 implements Supplier {
    public /* synthetic */ Transitions f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        Transitions transitions = this.f$0;
        transitions.getClass();
        Transitions.IShellTransitionsImpl iShellTransitionsImpl = new Transitions.IShellTransitionsImpl();
        iShellTransitionsImpl.attachInterface(iShellTransitionsImpl, "com.android.wm.shell.shared.IShellTransitions");
        iShellTransitionsImpl.mTransitions = transitions;
        return iShellTransitionsImpl;
    }
}
