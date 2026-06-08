package com.android.systemui.qs.tiles;

import android.net.ConnectivityManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AirplaneModeTile$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AirplaneModeTile f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AirplaneModeTile airplaneModeTile = this.f$0;
        boolean z = this.f$1;
        airplaneModeTile.getClass();
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        ((ConnectivityManager) airplaneModeTile.mLazyConnectivityManager.get()).setAirplaneMode(!z);
        return null;
    }
}
