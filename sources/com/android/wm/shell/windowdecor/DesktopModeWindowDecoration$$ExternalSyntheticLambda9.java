package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import java.util.Collections;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda9 implements Supplier {
    public /* synthetic */ DesktopModeWindowDecoration f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(this.f$0.mWindowDecorViewHolder);
        return appHeaderViewHolderAsAppHeader == null ? Collections.EMPTY_LIST : appHeaderViewHolderAsAppHeader.getOccludingElements();
    }
}
