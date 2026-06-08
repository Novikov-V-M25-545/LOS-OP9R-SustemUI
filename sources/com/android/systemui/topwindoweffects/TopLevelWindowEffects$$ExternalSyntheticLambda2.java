package com.android.systemui.topwindoweffects;

import com.android.systemui.topui.TopUiControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TopLevelWindowEffects$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                TopLevelWindowEffects topLevelWindowEffects = (TopLevelWindowEffects) obj;
                topLevelWindowEffects.animator = null;
                topLevelWindowEffects.isAnimationInterruptible = true;
                ((TopUiControllerImpl) topLevelWindowEffects.topUiController).setRequestTopUi("TopLevelWindowEffects", false);
                break;
            case 1:
                TopLevelWindowEffects topLevelWindowEffects2 = (TopLevelWindowEffects) obj;
                topLevelWindowEffects2.animator = null;
                topLevelWindowEffects2.isAnimationInterruptible = true;
                ((TopUiControllerImpl) topLevelWindowEffects2.topUiController).setRequestTopUi("TopLevelWindowEffects", false);
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
