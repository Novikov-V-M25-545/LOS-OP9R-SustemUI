package com.android.systemui.screenshot;

import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda3 implements Supplier {
    public /* synthetic */ TakeScreenshotService f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.mContext.getString(R.string.screenshot_blocked_by_admin);
    }
}
