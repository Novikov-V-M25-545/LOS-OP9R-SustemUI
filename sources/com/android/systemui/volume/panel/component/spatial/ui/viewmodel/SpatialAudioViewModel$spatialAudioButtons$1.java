package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SpatialAudioViewModel$spatialAudioButtons$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SpatialAudioViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpatialAudioViewModel$spatialAudioButtons$1(SpatialAudioViewModel spatialAudioViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = spatialAudioViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SpatialAudioViewModel$spatialAudioButtons$1 spatialAudioViewModel$spatialAudioButtons$1 = new SpatialAudioViewModel$spatialAudioButtons$1(this.this$0, (Continuation) obj3);
        spatialAudioViewModel$spatialAudioButtons$1.L$0 = (SpatialAudioEnabledModel) obj;
        spatialAudioViewModel$spatialAudioButtons$1.L$1 = (SpatialAudioAvailabilityModel) obj2;
        return spatialAudioViewModel$spatialAudioButtons$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SpatialAudioEnabledModel spatialAudioEnabledModel = (SpatialAudioEnabledModel) this.L$0;
        SpatialAudioAvailabilityModel spatialAudioAvailabilityModel = (SpatialAudioAvailabilityModel) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SpatialAudioEnabledModel.Companion.getClass();
        List list = SpatialAudioEnabledModel.Companion.values;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((SpatialAudioEnabledModel) obj2) instanceof SpatialAudioEnabledModel.HeadTrackingEnabled ? spatialAudioAvailabilityModel instanceof SpatialAudioAvailabilityModel.HeadTracking : true) {
                arrayList.add(obj2);
            }
        }
        SpatialAudioViewModel spatialAudioViewModel = this.this$0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            SpatialAudioEnabledModel spatialAudioEnabledModel2 = (SpatialAudioEnabledModel) obj3;
            ButtonViewModel buttonViewModelAccess$toViewModel = SpatialAudioViewModel.access$toViewModel(spatialAudioViewModel, spatialAudioEnabledModel2, Intrinsics.areEqual(spatialAudioEnabledModel2, spatialAudioEnabledModel), spatialAudioAvailabilityModel instanceof SpatialAudioAvailabilityModel.HeadTracking, false);
            SpatialAudioButtonViewModel spatialAudioButtonViewModel = new SpatialAudioButtonViewModel();
            spatialAudioButtonViewModel.model = spatialAudioEnabledModel2;
            spatialAudioButtonViewModel.button = buttonViewModelAccess$toViewModel;
            VarHandle.storeStoreFence();
            arrayList2.add(spatialAudioButtonViewModel);
        }
        return arrayList2;
    }
}
