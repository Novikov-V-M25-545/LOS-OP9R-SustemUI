package com.android.systemui.shade.carrier;

import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        Integer num = (Integer) obj;
        shadeCarrierGroupController.getClass();
        int iIntValue = num.intValue();
        int slotIndex = shadeCarrierGroupController.getSlotIndex(num.intValue());
        ShadeCarrierGroupController.IconData iconData = new ShadeCarrierGroupController.IconData();
        iconData.subId = iIntValue;
        iconData.slotIndex = slotIndex;
        VarHandle.storeStoreFence();
        return iconData;
    }
}
