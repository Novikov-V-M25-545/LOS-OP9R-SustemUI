package com.android.systemui.inputdevice.tutorial.ui.composable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TutorialActionState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map map = (Map) obj;
        Object obj2 = map.get("class");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (!Intrinsics.areEqual(str, TutorialActionState.NotStarted.class.getName()) && !Intrinsics.areEqual(str, TutorialActionState.InProgress.class.getName())) {
            if (Intrinsics.areEqual(str, TutorialActionState.Error.class.getName()) || Intrinsics.areEqual(str, TutorialActionState.InProgressAfterError.class.getName())) {
                return TutorialActionState.Error.INSTANCE;
            }
            if (Intrinsics.areEqual(str, TutorialActionState.Finished.class.getName())) {
                Object obj3 = map.get("animation");
                obj3.getClass();
                return new TutorialActionState.Finished(((Integer) obj3).intValue());
            }
        }
        return TutorialActionState.NotStarted.INSTANCE;
    }
}
