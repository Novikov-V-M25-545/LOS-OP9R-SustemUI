package com.android.systemui.user.domain.interactor;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadlessSystemUserModeImpl {
    public final CoroutineDispatcher backgroundDispatcher;

    public HeadlessSystemUserModeImpl(CoroutineDispatcher coroutineDispatcher) {
        this.backgroundDispatcher = coroutineDispatcher;
    }
}
