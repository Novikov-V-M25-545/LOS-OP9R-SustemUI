package com.android.systemui.user.ui.viewmodel;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarUserChipViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ StatusBarUserChipViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        UserSwitcherInteractor userSwitcherInteractor = this.f$0.interactor;
        userSwitcherInteractor.showUserSwitcher((Context) obj2, (Expandable) obj);
        return Unit.INSTANCE;
    }
}
