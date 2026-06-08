package com.android.systemui.volume.panel.ui.viewmodel;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.domain.model.ComponentModel;
import com.android.systemui.volume.panel.ui.composable.ComponentsFactory;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.android.systemui.volume.panel.ui.layout.DefaultComponentsLayoutManager;
import com.android.systemui.volume.panel.ui.layout.DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1;
import com.android.systemui.volume.panel.ui.layout.DefaultComponentsLayoutManager$layout$$inlined$sortedBy$3;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumePanelViewModel$componentsLayout$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ VolumePanelViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelViewModel$componentsLayout$1(VolumePanelViewModel volumePanelViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumePanelViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumePanelViewModel$componentsLayout$1 volumePanelViewModel$componentsLayout$1 = new VolumePanelViewModel$componentsLayout$1(this.this$0, (Continuation) obj3);
        volumePanelViewModel$componentsLayout$1.L$0 = (Collection) obj;
        volumePanelViewModel$componentsLayout$1.L$1 = (VolumePanelState) obj2;
        return volumePanelViewModel$componentsLayout$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Collection collection = (Collection) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Collection<ComponentModel> collection2 = collection;
        VolumePanelViewModel volumePanelViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        for (ComponentModel componentModel : collection2) {
            String str = componentModel.key;
            ComponentsFactory componentsFactory = volumePanelViewModel.volumePanelComponent.componentsFactory();
            String str2 = componentModel.key;
            if (!componentsFactory.componentByKey.containsKey(str2)) {
                throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Component for key=", str2, " is not bound.").toString());
            }
            ComposeVolumePanelUiComponent composeVolumePanelUiComponent = (ComposeVolumePanelUiComponent) ((Provider) MapsKt.getValue(componentsFactory.componentByKey, str2)).get();
            boolean z = componentModel.isAvailable;
            ComponentState componentState = new ComponentState();
            componentState.key = str;
            componentState.component = composeVolumePanelUiComponent;
            componentState.isVisible = z;
            VarHandle.storeStoreFence();
            arrayList.add(componentState);
        }
        DefaultComponentsLayoutManager defaultComponentsLayoutManager = (DefaultComponentsLayoutManager) this.this$0.volumePanelComponent.componentsLayoutManager();
        String str3 = defaultComponentsLayoutManager.bottomBar;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Collection collection3 = defaultComponentsLayoutManager.headerComponents;
            String str4 = ((ComponentState) obj3).key;
            if (!collection3.contains(str4) && !defaultComponentsLayoutManager.footerComponents.contains(str4) && !Intrinsics.areEqual(str4, str3)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList.get(i3);
            i3++;
            if (defaultComponentsLayoutManager.headerComponents.contains(((ComponentState) obj4).key)) {
                arrayList3.add(obj4);
            }
        }
        DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 defaultComponentsLayoutManager$layout$$inlined$sortedBy$1 = new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1(0);
        defaultComponentsLayoutManager$layout$$inlined$sortedBy$1.this$0 = defaultComponentsLayoutManager;
        VarHandle.storeStoreFence();
        List listSortedWith = CollectionsKt.sortedWith(arrayList3, defaultComponentsLayoutManager$layout$$inlined$sortedBy$1);
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj5 = arrayList.get(i4);
            i4++;
            if (defaultComponentsLayoutManager.footerComponents.contains(((ComponentState) obj5).key)) {
                arrayList4.add(obj5);
            }
        }
        DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 defaultComponentsLayoutManager$layout$$inlined$sortedBy$12 = new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1(1);
        defaultComponentsLayoutManager$layout$$inlined$sortedBy$12.this$0 = defaultComponentsLayoutManager;
        VarHandle.storeStoreFence();
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList4, defaultComponentsLayoutManager$layout$$inlined$sortedBy$12);
        List listSortedWith3 = CollectionsKt.sortedWith(arrayList2, new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$3());
        int size4 = arrayList.size();
        while (true) {
            if (i >= size4) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
            if (Intrinsics.areEqual(((ComponentState) obj2).key, str3)) {
                break;
            }
        }
        ComponentState componentState2 = (ComponentState) obj2;
        if (componentState2 == null) {
            throw new IllegalStateException("VolumePanelComponents.BOTTOM_BAR must be present in the default components layout.");
        }
        ComponentsLayout componentsLayout = new ComponentsLayout();
        componentsLayout.headerComponents = listSortedWith;
        componentsLayout.contentComponents = listSortedWith3;
        componentsLayout.footerComponents = listSortedWith2;
        componentsLayout.bottomBarComponent = componentState2;
        VarHandle.storeStoreFence();
        return componentsLayout;
    }
}
