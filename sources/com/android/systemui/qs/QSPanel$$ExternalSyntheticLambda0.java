package com.android.systemui.qs;

import android.content.res.Configuration;
import com.android.systemui.qs.QSPanel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPanel$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ Configuration f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Configuration configuration = this.f$0;
        int i = QSPanel.$r8$clinit;
        ((QSPanelControllerBase$$ExternalSyntheticLambda2) ((QSPanel.OnConfigurationChangedListener) obj)).f$0.mConfigurationListener.onConfigChanged(configuration);
    }
}
