package com.android.wm.shell.onehanded;

import com.android.wm.shell.onehanded.OneHandedController;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedController$$ExternalSyntheticLambda9 implements Supplier {
    public /* synthetic */ OneHandedController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        OneHandedController oneHandedController = this.f$0;
        oneHandedController.getClass();
        OneHandedController.IOneHandedImpl iOneHandedImpl = new OneHandedController.IOneHandedImpl();
        iOneHandedImpl.attachInterface(iOneHandedImpl, "com.android.wm.shell.onehanded.IOneHanded");
        iOneHandedImpl.mController = oneHandedController;
        return iOneHandedImpl;
    }
}
