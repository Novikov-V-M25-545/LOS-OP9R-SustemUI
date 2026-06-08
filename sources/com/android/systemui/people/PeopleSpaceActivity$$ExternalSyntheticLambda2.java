package com.android.systemui.people;

import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceActivity$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ PeopleSpaceActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PeopleSpaceActivity peopleSpaceActivity = this.f$0;
        PeopleViewModel.Result result = (PeopleViewModel.Result) obj;
        int i = PeopleSpaceActivity.$r8$clinit;
        if (result instanceof PeopleViewModel.Result.Success) {
            peopleSpaceActivity.getClass();
            peopleSpaceActivity.setResult(-1, ((PeopleViewModel.Result.Success) result).data);
        } else {
            peopleSpaceActivity.setResult(0);
        }
        peopleSpaceActivity.finish();
        return Unit.INSTANCE;
    }
}
