package com.android.systemui.complication;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationCollectionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ComplicationCollectionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComplicationCollectionViewModel complicationCollectionViewModel = this.f$0;
        complicationCollectionViewModel.getClass();
        Stream stream = ((Collection) obj).stream();
        ComplicationCollectionViewModel$$ExternalSyntheticLambda1 complicationCollectionViewModel$$ExternalSyntheticLambda1 = new ComplicationCollectionViewModel$$ExternalSyntheticLambda1();
        complicationCollectionViewModel$$ExternalSyntheticLambda1.f$0 = complicationCollectionViewModel;
        VarHandle.storeStoreFence();
        return (Collection) stream.map(complicationCollectionViewModel$$ExternalSyntheticLambda1).collect(Collectors.toSet());
    }
}
