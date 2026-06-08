package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatusBarElementProvider statusBarElementProvider = this.f$0;
        StatusBarElementProvider.StatusBarElement statusBarElement = new StatusBarElementProvider.StatusBarElement();
        statusBarElement.this$0 = statusBarElementProvider;
        statusBarElement.key = LockscreenElementKeys.INSTANCE.getStatusBar();
        statusBarElement.context = statusBarElementProvider.context;
        VarHandle.storeStoreFence();
        return Collections.singletonList(statusBarElement);
    }
}
