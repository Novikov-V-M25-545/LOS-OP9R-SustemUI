package com.android.systemui.wallet.dagger;

import android.content.Context;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WalletModule_ProvideQuickAccessWalletClientFactory implements Provider {
    public static QuickAccessWalletClient provideQuickAccessWalletClient(Context context, Executor executor) {
        QuickAccessWalletClient quickAccessWalletClientCreate = QuickAccessWalletClient.create(context, executor);
        quickAccessWalletClientCreate.getClass();
        return quickAccessWalletClientCreate;
    }
}
