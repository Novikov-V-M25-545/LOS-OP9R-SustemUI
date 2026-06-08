package com.android.systemui.qs;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPanelControllerBase$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ QSPanelControllerBase f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QSPanelControllerBase qSPanelControllerBase = this.f$0;
        Boolean bool = (Boolean) obj;
        Consumer consumer = qSPanelControllerBase.mMediaVisibilityChangedListener;
        if (consumer != null) {
            consumer.accept(bool);
        }
        qSPanelControllerBase.switchTileLayout(false);
        return null;
    }
}
