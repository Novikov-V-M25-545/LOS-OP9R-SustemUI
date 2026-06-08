package com.android.wm.shell.back;

import com.android.wm.shell.back.BackAnimationController.IBackAnimationImpl;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda5 implements Supplier {
    public /* synthetic */ BackAnimationController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        BackAnimationController backAnimationController = this.f$0;
        return backAnimationController.new IBackAnimationImpl(backAnimationController);
    }
}
