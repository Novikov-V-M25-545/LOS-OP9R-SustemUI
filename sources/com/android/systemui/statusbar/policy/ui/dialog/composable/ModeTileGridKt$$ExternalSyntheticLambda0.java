package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridScope$items$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        boolean z = this.f$1;
        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj;
        int size = ((List) mutableState.getValue()).size();
        ModeTileGridKt$$ExternalSyntheticLambda2 modeTileGridKt$$ExternalSyntheticLambda2 = new ModeTileGridKt$$ExternalSyntheticLambda2();
        modeTileGridKt$$ExternalSyntheticLambda2.f$0 = mutableState;
        VarHandle.storeStoreFence();
        ModeTileGridKt$$ExternalSyntheticLambda3 modeTileGridKt$$ExternalSyntheticLambda3 = new ModeTileGridKt$$ExternalSyntheticLambda3();
        modeTileGridKt$$ExternalSyntheticLambda3.f$0 = z;
        modeTileGridKt$$ExternalSyntheticLambda3.f$1 = mutableState;
        VarHandle.storeStoreFence();
        lazyGridIntervalContent.items(size, modeTileGridKt$$ExternalSyntheticLambda2, null, LazyGridScope$items$1.INSTANCE, ComposableLambdaKt.composableLambdaInstance(9169067, true, modeTileGridKt$$ExternalSyntheticLambda3));
        return Unit.INSTANCE;
    }
}
