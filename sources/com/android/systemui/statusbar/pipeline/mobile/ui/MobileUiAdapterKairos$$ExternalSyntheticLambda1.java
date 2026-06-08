package com.android.systemui.statusbar.pipeline.mobile.ui;

import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileUiAdapterKairos$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ MobileUiAdapterKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileUiAdapterKairos mobileUiAdapterKairos = this.f$0;
        Pair pair = (Pair) obj2;
        List list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        MobileViewLogger mobileViewLogger = mobileUiAdapterKairos.logger;
        StatusBarIconController statusBarIconController = mobileUiAdapterKairos.iconController;
        mobileViewLogger.logUiAdapterSubIdsSentToIconController(list, zBooleanValue);
        mobileUiAdapterKairos.lastValue = list;
        if (zBooleanValue) {
            ((StatusBarIconControllerImpl) statusBarIconController).setNewMobileIconSubIds(EmptyList.INSTANCE);
        } else {
            ((StatusBarIconControllerImpl) statusBarIconController).setNewMobileIconSubIds(list);
        }
        return Unit.INSTANCE;
    }
}
