package com.android.systemui.navigationbar.views;

import android.graphics.Rect;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBarView$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NavigationBarView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NavigationBarView navigationBarView = this.f$0;
        int i = NavigationBarView.$r8$clinit;
        navigationBarView.getClass();
        NavigationBarView$$ExternalSyntheticLambda3 navigationBarView$$ExternalSyntheticLambda3 = new NavigationBarView$$ExternalSyntheticLambda3();
        navigationBarView$$ExternalSyntheticLambda3.f$0 = navigationBarView;
        navigationBarView$$ExternalSyntheticLambda3.f$1 = (Rect) obj;
        VarHandle.storeStoreFence();
        navigationBarView.post(navigationBarView$$ExternalSyntheticLambda3);
    }
}
