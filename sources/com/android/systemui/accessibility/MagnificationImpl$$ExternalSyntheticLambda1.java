package com.android.systemui.accessibility;

import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationModeSwitch;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$$ExternalSyntheticLambda1 implements MagnificationModeSwitch.ClickListener {
    public /* synthetic */ MagnificationImpl f$0;

    @Override // com.android.systemui.accessibility.MagnificationModeSwitch.ClickListener
    public final void onClick(int i) {
        MagnificationImpl magnificationImpl = this.f$0;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
        MagnificationImpl$$ExternalSyntheticLambda3 magnificationImpl$$ExternalSyntheticLambda3 = new MagnificationImpl$$ExternalSyntheticLambda3(0);
        magnificationImpl$$ExternalSyntheticLambda3.f$0 = magnificationImpl;
        magnificationImpl$$ExternalSyntheticLambda3.f$1 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$$ExternalSyntheticLambda3);
    }
}
