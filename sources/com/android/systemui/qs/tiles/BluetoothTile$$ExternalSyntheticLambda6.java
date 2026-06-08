package com.android.systemui.qs.tiles;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Runnable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Runnable runnable = this.f$0;
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        runnable.run();
        return null;
    }
}
