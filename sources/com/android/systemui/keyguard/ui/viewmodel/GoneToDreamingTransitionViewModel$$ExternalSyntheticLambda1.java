package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ GoneToDreamingTransitionViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.element = ((Boolean) ((ShadeInteractorImpl) ((ShadeInteractor) this.f$1.shadeInteractor.get())).baseShadeInteractor.isAnyExpanded().getValue()).booleanValue();
        return Unit.INSTANCE;
    }
}
