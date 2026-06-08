package com.android.wm.shell.shared.multiinstance;

import android.view.View;
import com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ManageWindowsViewContainer$ManageWindowsView$generateIconViews$1 implements View.OnClickListener {
    public /* synthetic */ int $taskId;
    public /* synthetic */ ManageWindowsViewContainer.ManageWindowsView this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 function1 = this.this$0.onIconClickListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.$taskId));
        }
    }
}
