package com.android.systemui.dreams.homecontrols;

import android.window.TaskFragmentInfo;
import com.android.systemui.log.core.Logger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class HomeControlsDreamServiceImpl$onAttachedToWindow$2 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = (HomeControlsDreamServiceImpl) this.receiver;
        homeControlsDreamServiceImpl.getClass();
        if (((TaskFragmentInfo) obj).isEmpty()) {
            Logger.d$default(homeControlsDreamServiceImpl.logger, "Finishing dream due to TaskFragment being empty", null, 2, null);
            homeControlsDreamServiceImpl.endDream(true);
        }
        return Unit.INSTANCE;
    }
}
