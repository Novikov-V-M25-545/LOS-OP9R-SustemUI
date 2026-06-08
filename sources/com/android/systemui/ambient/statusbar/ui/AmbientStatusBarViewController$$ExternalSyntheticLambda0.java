package com.android.systemui.ambient.statusbar.ui;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientStatusBarViewController f$0;

    public /* synthetic */ AmbientStatusBarViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                throw AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m(obj);
            case 1:
                this.f$0.updateWifiUnavailableStatusIcon(((WifiNetworkModel) obj) instanceof WifiNetworkModel.Active);
                return;
            case 2:
                AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
                ambientStatusBarViewController.mCommunalVisible = ((Boolean) obj).booleanValue();
                ambientStatusBarViewController.updateVisibility();
                return;
            default:
                throw AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m(obj);
        }
    }
}
