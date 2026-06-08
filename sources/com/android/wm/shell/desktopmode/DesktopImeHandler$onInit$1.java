package com.android.wm.shell.desktopmode;

import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopImeHandler$onInit$1 implements Consumer {
    public /* synthetic */ DesktopImeHandler this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DesktopModeWindowDecorViewModel) obj).mCaptionTouchStatusListener = this.this$0;
    }
}
