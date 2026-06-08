package com.android.systemui.shade.carrier;

import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda2 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = ((ShadeCarrierGroupController.IconData) obj).slotIndex;
        return i < 3 && i != -1;
    }
}
