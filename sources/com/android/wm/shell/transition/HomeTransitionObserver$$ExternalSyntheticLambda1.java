package com.android.wm.shell.transition;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HomeTransitionObserver$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HomeTransitionObserver f$0;
    public /* synthetic */ Transitions f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                HomeTransitionObserver homeTransitionObserver = this.f$0;
                Transitions transitions = this.f$1;
                homeTransitionObserver.getClass();
                transitions.registerObserver(homeTransitionObserver);
                break;
            default:
                HomeTransitionObserver homeTransitionObserver2 = this.f$0;
                Transitions transitions2 = this.f$1;
                homeTransitionObserver2.getClass();
                transitions2.mObservers.remove(homeTransitionObserver2);
                break;
        }
    }
}
