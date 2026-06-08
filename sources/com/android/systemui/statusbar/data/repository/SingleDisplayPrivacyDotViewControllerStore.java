package com.android.systemui.statusbar.data.repository;

import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.display.data.repository.SingleDisplayStore;
import com.android.systemui.statusbar.events.PrivacyDotViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleDisplayPrivacyDotViewControllerStore implements PrivacyDotViewControllerStore, PerDisplayStore {
    public final /* synthetic */ SingleDisplayStore $$delegate_0;

    public SingleDisplayPrivacyDotViewControllerStore(PrivacyDotViewController privacyDotViewController) {
        this.$$delegate_0 = new SingleDisplayStore(privacyDotViewController);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return (PrivacyDotViewController) this.$$delegate_0.defaultDisplay;
    }
}
