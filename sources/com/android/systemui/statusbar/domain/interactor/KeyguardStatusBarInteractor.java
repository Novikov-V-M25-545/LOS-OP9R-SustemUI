package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.KeyguardStatusBarRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardStatusBarInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isKeyguardUserSwitcherEnabled;

    public KeyguardStatusBarInteractor(KeyguardStatusBarRepositoryImpl keyguardStatusBarRepositoryImpl) {
        this.isKeyguardUserSwitcherEnabled = keyguardStatusBarRepositoryImpl.isKeyguardUserSwitcherEnabled;
    }
}
