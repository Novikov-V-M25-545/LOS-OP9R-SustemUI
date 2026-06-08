package com.android.wm.shell.shared.bubbles;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DropTargetManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DropTargetManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DropTargetManager dropTargetManager = this.f$0;
        switch (i) {
            case 0:
                dropTargetManager.container.removeView(dropTargetManager.dropTargetView);
                break;
            default:
                dropTargetManager.container.removeView(dropTargetManager.secondDropTargetView);
                dropTargetManager.secondDropTargetView = null;
                break;
        }
        return Unit.INSTANCE;
    }
}
