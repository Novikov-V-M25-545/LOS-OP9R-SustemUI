package com.android.systemui.people.ui.viewmodel;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.android.systemui.people.data.repository.PeopleTileRepository;
import com.android.systemui.people.data.repository.PeopleWidgetRepository;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleViewModel extends ViewModel {
    public Function0 clearResult;
    public Function1 onTileClicked;
    public Function0 onTileRefreshRequested;
    public Function0 onUserJourneyCancelled;
    public Function1 onWidgetIdChanged;
    public ReadonlyStateFlow priorityTiles;
    public ReadonlyStateFlow recentTiles;
    public ReadonlyStateFlow result;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements ViewModelProvider.Factory {
        public Context context;
        public PeopleTileRepository tileRepository;
        public PeopleWidgetRepository widgetRepository;

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            if (!Intrinsics.areEqual(cls, PeopleViewModel.class)) {
                throw new IllegalStateException("Check failed.");
            }
            Context context = this.context;
            PeopleTileRepository peopleTileRepository = this.tileRepository;
            PeopleWidgetRepository peopleWidgetRepository = this.widgetRepository;
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(PeopleViewModelKt.PeopleViewModel$priorityTiles(peopleTileRepository, context));
            StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(PeopleViewModelKt.PeopleViewModel$recentTiles(peopleTileRepository, context));
            StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(0);
            StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
            ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
            ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
            ReadonlyStateFlow readonlyStateFlow3 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
            PeopleViewModelKt$PeopleViewModel$1 peopleViewModelKt$PeopleViewModel$1 = new PeopleViewModelKt$PeopleViewModel$1(stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow2, peopleTileRepository, context);
            PeopleViewModelKt$PeopleViewModel$2 peopleViewModelKt$PeopleViewModel$2 = new PeopleViewModelKt$PeopleViewModel$2(stateFlowImplMutableStateFlow3);
            PeopleViewModelKt$PeopleViewModel$3 peopleViewModelKt$PeopleViewModel$3 = new PeopleViewModelKt$PeopleViewModel$3(stateFlowImplMutableStateFlow4);
            PeopleViewModelKt$PeopleViewModel$4 peopleViewModelKt$PeopleViewModel$4 = new PeopleViewModelKt$PeopleViewModel$4(stateFlowImplMutableStateFlow3, peopleWidgetRepository, stateFlowImplMutableStateFlow4);
            PeopleViewModelKt$PeopleViewModel$5 peopleViewModelKt$PeopleViewModel$5 = new PeopleViewModelKt$PeopleViewModel$5(stateFlowImplMutableStateFlow4);
            PeopleViewModel peopleViewModel = new PeopleViewModel();
            peopleViewModel.priorityTiles = readonlyStateFlow;
            peopleViewModel.recentTiles = readonlyStateFlow2;
            peopleViewModel.result = readonlyStateFlow3;
            peopleViewModel.onTileRefreshRequested = peopleViewModelKt$PeopleViewModel$1;
            peopleViewModel.onWidgetIdChanged = peopleViewModelKt$PeopleViewModel$2;
            peopleViewModel.clearResult = peopleViewModelKt$PeopleViewModel$3;
            peopleViewModel.onTileClicked = peopleViewModelKt$PeopleViewModel$4;
            peopleViewModel.onUserJourneyCancelled = peopleViewModelKt$PeopleViewModel$5;
            VarHandle.storeStoreFence();
            return peopleViewModel;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Result {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Cancelled extends Result {
            public static final Cancelled INSTANCE = new Cancelled();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Success extends Result {
            public Intent data;
        }
    }
}
