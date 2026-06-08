package com.android.systemui;

import com.android.systemui.LauncherProxyService;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda29 implements Supplier {
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
        return Boolean.valueOf(LauncherProxyService.this.mHandler.post(this.f$1));
    }
}
