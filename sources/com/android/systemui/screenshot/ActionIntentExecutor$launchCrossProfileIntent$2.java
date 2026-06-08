package com.android.systemui.screenshot;

import android.content.Intent;
import android.os.Bundle;
import com.android.internal.infra.ServiceConnector;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionIntentExecutor$launchCrossProfileIntent$2 implements ServiceConnector.VoidJob {
    public /* synthetic */ Bundle $bundle;
    public /* synthetic */ CompletableDeferredImpl $completion;
    public /* synthetic */ Intent $intent;

    public final void runNoResult(Object obj) {
        this.$intent.collectExtraIntentKeys();
        ((ICrossProfileService) obj).launchIntent(this.$intent, this.$bundle);
        this.$completion.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }
}
