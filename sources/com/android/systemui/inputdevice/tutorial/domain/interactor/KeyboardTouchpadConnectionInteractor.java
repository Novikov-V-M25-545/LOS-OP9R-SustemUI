package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl;
import com.android.systemui.touchpad.data.repository.TouchpadRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadConnectionInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 connectionState;

    public KeyboardTouchpadConnectionInteractor(KeyboardRepositoryImpl keyboardRepositoryImpl, TouchpadRepositoryImpl touchpadRepositoryImpl) {
        this.connectionState = FlowKt.flowCombine(keyboardRepositoryImpl.isAnyKeyboardConnected, touchpadRepositoryImpl.isAnyTouchpadConnected, new KeyboardTouchpadConnectionInteractor$connectionState$1(3, null));
    }
}
