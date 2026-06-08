package com.android.systemui.people.ui.viewmodel;

import android.content.Intent;
import com.android.systemui.people.data.repository.PeopleWidgetRepository;
import com.android.systemui.people.data.repository.PeopleWidgetRepositoryImpl;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class PeopleViewModelKt$PeopleViewModel$4 extends FunctionReferenceImpl implements Function1 {
    final /* synthetic */ MutableStateFlow $appWidgetId;
    final /* synthetic */ MutableStateFlow $result;
    final /* synthetic */ PeopleWidgetRepository $widgetRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeopleViewModelKt$PeopleViewModel$4(StateFlowImpl stateFlowImpl, PeopleWidgetRepository peopleWidgetRepository, StateFlowImpl stateFlowImpl2) {
        super(1, Intrinsics.Kotlin.class, "onTileClicked", "PeopleViewModel$onTileClicked(Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/android/systemui/people/data/repository/PeopleWidgetRepository;Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/android/systemui/people/ui/viewmodel/PeopleTileViewModel;)V", 0);
        this.$appWidgetId = stateFlowImpl;
        this.$widgetRepository = peopleWidgetRepository;
        this.$result = stateFlowImpl2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableStateFlow mutableStateFlow = this.$appWidgetId;
        PeopleWidgetRepository peopleWidgetRepository = this.$widgetRepository;
        MutableStateFlow mutableStateFlow2 = this.$result;
        ((PeopleWidgetRepositoryImpl) peopleWidgetRepository).peopleSpaceWidgetManager.addNewWidget(((Number) mutableStateFlow.getValue()).intValue(), ((PeopleTileViewModel) obj).key);
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", ((Number) mutableStateFlow.getValue()).intValue());
        PeopleViewModel.Result.Success success = new PeopleViewModel.Result.Success();
        success.data = intent;
        VarHandle.storeStoreFence();
        mutableStateFlow2.setValue(success);
        return Unit.INSTANCE;
    }
}
