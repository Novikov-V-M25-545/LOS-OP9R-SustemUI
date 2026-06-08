package com.android.systemui.decor;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BoundDecorProvider extends DecorProvider {
    public final Lazy alignedBounds$delegate;

    public BoundDecorProvider() {
        BoundDecorProvider$$ExternalSyntheticLambda0 boundDecorProvider$$ExternalSyntheticLambda0 = new BoundDecorProvider$$ExternalSyntheticLambda0();
        boundDecorProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.alignedBounds$delegate = LazyKt__LazyJVMKt.lazy(boundDecorProvider$$ExternalSyntheticLambda0);
    }

    public abstract int getAlignedBound();

    @Override // com.android.systemui.decor.DecorProvider
    public final List getAlignedBounds() {
        return (List) this.alignedBounds$delegate.getValue();
    }
}
