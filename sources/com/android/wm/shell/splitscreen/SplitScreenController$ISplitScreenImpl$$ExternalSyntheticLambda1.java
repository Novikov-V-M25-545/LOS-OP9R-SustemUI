package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.ISplitScreenImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SplitScreenController.ISplitScreenImpl iSplitScreenImpl = this.f$0;
                iSplitScreenImpl.mSelectListener.register((ISplitSelectListener$Stub$Proxy) this.f$1);
                break;
            default:
                SplitScreenController.ISplitScreenImpl iSplitScreenImpl2 = this.f$0;
                iSplitScreenImpl2.mListener.register((ISplitScreenListener$Stub$Proxy) this.f$1);
                break;
        }
    }
}
