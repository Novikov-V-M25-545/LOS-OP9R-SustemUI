package com.android.wm.shell.desktopmode.multidesks;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeskSwitchTransitionHandler$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeskSwitchTransitionHandler f$0;
    public /* synthetic */ DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 f$1;

    public /* synthetic */ DeskSwitchTransitionHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda1 = this.f$1;
        switch (i) {
            case 0:
                DeskSwitchTransitionHandler.logD$7("lateral animation finished", new Object[0]);
                deskSwitchTransitionHandler$$ExternalSyntheticLambda1.invoke();
                break;
            case 1:
                DeskSwitchTransitionHandler.logD$7("fade out animation finished", new Object[0]);
                deskSwitchTransitionHandler$$ExternalSyntheticLambda1.invoke();
                break;
            default:
                DeskSwitchTransitionHandler.logD$7("fade in animation finished", new Object[0]);
                deskSwitchTransitionHandler$$ExternalSyntheticLambda1.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
