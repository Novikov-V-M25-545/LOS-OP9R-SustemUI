package com.android.systemui.dreams.homecontrols.system;

import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HomeControlsRemoteService$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HomeControlsRemoteServiceBinder.Factory f$0;
    public /* synthetic */ HomeControlsRemoteService f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeControlsRemoteServiceBinder.Factory factory = this.f$0;
        HomeControlsRemoteService homeControlsRemoteService = this.f$1;
        int i = HomeControlsRemoteService.$r8$clinit;
        return factory.create(homeControlsRemoteService);
    }
}
