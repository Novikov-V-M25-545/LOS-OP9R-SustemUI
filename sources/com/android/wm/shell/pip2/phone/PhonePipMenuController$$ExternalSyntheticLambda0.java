package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.PipBoundsState;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda0 implements PipBoundsState.OnPipComponentChangedListener {
    public /* synthetic */ PhonePipMenuController f$0;

    @Override // com.android.wm.shell.common.pip.PipBoundsState.OnPipComponentChangedListener
    public final void onPipComponentChanged() {
        PhonePipMenuController phonePipMenuController = this.f$0;
        List list = phonePipMenuController.mAppActions;
        if (list != null) {
            list.clear();
        }
        phonePipMenuController.mCloseAction = null;
    }
}
