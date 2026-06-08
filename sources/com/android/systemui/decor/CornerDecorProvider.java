package com.android.systemui.decor;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CornerDecorProvider extends DecorProvider {
    public final Lazy alignedBounds$delegate;

    public CornerDecorProvider() {
        CornerDecorProvider$$ExternalSyntheticLambda0 cornerDecorProvider$$ExternalSyntheticLambda0 = new CornerDecorProvider$$ExternalSyntheticLambda0();
        cornerDecorProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.alignedBounds$delegate = LazyKt__LazyJVMKt.lazy(cornerDecorProvider$$ExternalSyntheticLambda0);
    }

    public abstract int getAlignedBound1();

    public abstract int getAlignedBound2();

    @Override // com.android.systemui.decor.DecorProvider
    public final List getAlignedBounds() {
        return (List) this.alignedBounds$delegate.getValue();
    }
}
