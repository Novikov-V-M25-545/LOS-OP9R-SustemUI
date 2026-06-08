package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpAppearanceController$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ HeadsUpAppearanceController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        HeadsUpAppearanceController headsUpAppearanceController = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        boolean z = fFloatValue != headsUpAppearanceController.mExpandedHeight;
        headsUpAppearanceController.mExpandedHeight = fFloatValue;
        headsUpAppearanceController.mAppearFraction = fFloatValue2;
        if (z) {
            Stream allEntries = ((HeadsUpManagerImpl) headsUpAppearanceController.mHeadsUpManager).getAllEntries();
            HeadsUpAppearanceController$$ExternalSyntheticLambda0 headsUpAppearanceController$$ExternalSyntheticLambda0 = new HeadsUpAppearanceController$$ExternalSyntheticLambda0(1);
            headsUpAppearanceController$$ExternalSyntheticLambda0.f$0 = headsUpAppearanceController;
            VarHandle.storeStoreFence();
            allEntries.forEach(headsUpAppearanceController$$ExternalSyntheticLambda0);
        }
    }
}
