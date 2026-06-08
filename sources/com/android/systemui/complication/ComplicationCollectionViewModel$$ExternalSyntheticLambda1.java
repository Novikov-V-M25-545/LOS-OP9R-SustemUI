package com.android.systemui.complication;

import com.android.systemui.complication.ComplicationId;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.util.HashMap;
import java.util.function.Function;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationCollectionViewModel$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ ComplicationCollectionViewModel f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Complication complication = (Complication) obj;
        ComplicationViewModelTransformer complicationViewModelTransformer = this.f$0.mTransformer;
        if (!complicationViewModelTransformer.mComplicationIdMapping.containsKey(complication)) {
            HashMap map = complicationViewModelTransformer.mComplicationIdMapping;
            ComplicationId.Factory factory = complicationViewModelTransformer.mComplicationIdFactory;
            int i = factory.mNextId;
            factory.mNextId = i + 1;
            ComplicationId complicationId = new ComplicationId();
            complicationId.mId = i;
            map.put(complication, complicationId);
        }
        ComplicationId complicationId2 = (ComplicationId) complicationViewModelTransformer.mComplicationIdMapping.get(complication);
        ComplicationViewModelProvider viewModelProvider = ((DaggerReferenceGlobalRootComponent.ComplicationViewModelComponentImpl) complicationViewModelTransformer.mViewModelComponentFactory.create(complication, complicationId2)).getViewModelProvider();
        return (ComplicationViewModel) viewModelProvider.impl.getViewModel$lifecycle_viewmodel(Reflection.getOrCreateKotlinClass(ComplicationViewModel.class), complicationId2.toString());
    }
}
