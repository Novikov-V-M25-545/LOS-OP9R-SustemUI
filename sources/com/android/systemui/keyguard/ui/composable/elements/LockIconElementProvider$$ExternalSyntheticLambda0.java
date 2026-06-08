package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockIconElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LockIconElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LockIconElementProvider lockIconElementProvider = this.f$0;
        LockIconElementProvider.LockIconElement lockIconElement = new LockIconElementProvider.LockIconElement();
        lockIconElement.this$0 = lockIconElementProvider;
        lockIconElement.key = LockscreenElementKeys.INSTANCE.getLockIcon();
        lockIconElement.context = lockIconElementProvider.context;
        VarHandle.storeStoreFence();
        return Collections.singletonList(lockIconElement);
    }
}
