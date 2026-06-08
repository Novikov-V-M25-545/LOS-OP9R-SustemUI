package com.android.systemui.statusbar.core;

import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class StatusBarOrchestrator$barModeAppearance$3 extends AdaptedFunctionReference implements Function5 {
    public static final StatusBarOrchestrator$barModeAppearance$3 INSTANCE = new StatusBarOrchestrator$barModeAppearance$3();

    public StatusBarOrchestrator$barModeAppearance$3() {
        super(5, StatusBarOrchestrator.BarModeAppearance.class, "<init>", "<init>(ZLcom/android/systemui/statusbar/phone/PhoneStatusBarTransitions;Lcom/android/systemui/statusbar/data/model/StatusBarMode;Z)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        StatusBarOrchestrator.BarModeAppearance barModeAppearance = new StatusBarOrchestrator.BarModeAppearance();
        barModeAppearance.animate = zBooleanValue;
        barModeAppearance.barTransitions = (PhoneStatusBarTransitions) obj2;
        barModeAppearance.statusBarMode = (StatusBarMode) obj3;
        barModeAppearance.isTransientShown = zBooleanValue2;
        VarHandle.storeStoreFence();
        return barModeAppearance;
    }
}
