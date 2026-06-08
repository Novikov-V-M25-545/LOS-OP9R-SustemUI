package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 = new HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1(3, (Continuation) obj3);
        homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.L$0 = (List) obj;
        homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.L$1 = (Set) obj2;
        return homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeControlsComponentInteractor.PanelComponent panelComponent;
        List<ControlsServiceInfo> list = (List) this.L$0;
        Set set = (Set) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (ControlsServiceInfo controlsServiceInfo : list) {
            ComponentName componentName = controlsServiceInfo.panelActivity;
            if (!set.contains(controlsServiceInfo.componentName.getPackageName()) || componentName == null) {
                panelComponent = null;
            } else {
                ComponentName componentName2 = controlsServiceInfo.componentName;
                panelComponent = new HomeControlsComponentInteractor.PanelComponent();
                panelComponent.componentName = componentName2;
                panelComponent.panelActivity = componentName;
                VarHandle.storeStoreFence();
            }
            if (panelComponent != null) {
                arrayList.add(panelComponent);
            }
        }
        return arrayList;
    }
}
