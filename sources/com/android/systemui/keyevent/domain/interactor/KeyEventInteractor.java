package com.android.systemui.keyevent.domain.interactor;

import com.android.systemui.keyevent.data.repository.KeyEventRepositoryImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyEventInteractor {
    public final Flow isPowerButtonDown;

    public KeyEventInteractor(KeyEventRepositoryImpl keyEventRepositoryImpl) {
        this.isPowerButtonDown = keyEventRepositoryImpl.isPowerButtonDown;
    }
}
