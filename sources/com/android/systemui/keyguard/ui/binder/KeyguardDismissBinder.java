package com.android.systemui.keyguard.ui.binder;

import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissBinder implements CoreStartable {
    public final KeyguardDismissInteractor interactor;
    public final KeyguardLogger keyguardLogger;
    public final SelectedUserInteractor selectedUserInteractor;
    public final KeyguardViewMediator.AnonymousClass5 viewMediatorCallback;

    public KeyguardDismissBinder(KeyguardDismissInteractor keyguardDismissInteractor, SelectedUserInteractor selectedUserInteractor, KeyguardViewMediator.AnonymousClass5 anonymousClass5, CoroutineScope coroutineScope, KeyguardLogger keyguardLogger) {
        this.interactor = keyguardDismissInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.viewMediatorCallback = anonymousClass5;
        this.keyguardLogger = keyguardLogger;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
