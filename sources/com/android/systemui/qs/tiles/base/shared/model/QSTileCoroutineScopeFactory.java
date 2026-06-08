package com.android.systemui.qs.tiles.base.shared.model;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileCoroutineScopeFactory {
    public final CoroutineDispatcher bgDispatcher;

    public QSTileCoroutineScopeFactory(CoroutineDispatcher coroutineDispatcher) {
        this.bgDispatcher = coroutineDispatcher;
    }
}
