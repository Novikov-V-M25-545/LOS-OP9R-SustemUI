package com.android.systemui.classifier.domain.interactor;

import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.plugins.FalsingManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FalsingInteractor {
    public final FalsingCollector collector;
    public final FalsingManager manager;

    public FalsingInteractor(FalsingCollector falsingCollector, FalsingManager falsingManager) {
        this.collector = falsingCollector;
        this.manager = falsingManager;
    }
}
