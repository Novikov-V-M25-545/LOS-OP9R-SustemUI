package com.android.systemui.navigationbar.views;

import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.pip.Pip;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda21 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBarView f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        NavigationBarView navigationBarView = this.f$0;
        switch (i) {
            case 0:
                ((Pip) obj).addPipExclusionBoundsChangeListener(navigationBarView.mPipListener);
                break;
            case 1:
                navigationBarView.mEdgeBackGestureHandler.setBackAnimation((BackAnimationController.BackAnimationImpl) obj);
                break;
            default:
                ((Pip) obj).removePipExclusionBoundsChangeListener(navigationBarView.mPipListener);
                break;
        }
    }
}
