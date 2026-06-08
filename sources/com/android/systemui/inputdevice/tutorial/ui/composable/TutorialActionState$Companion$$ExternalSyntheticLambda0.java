package com.android.systemui.inputdevice.tutorial.ui.composable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TutorialActionState$Companion$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TutorialActionState tutorialActionState = (TutorialActionState) obj2;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("class", tutorialActionState.getClass().getName());
        if (tutorialActionState instanceof TutorialActionState.Finished) {
            mapBuilder.put("animation", Integer.valueOf(((TutorialActionState.Finished) tutorialActionState).successAnimation));
        }
        return mapBuilder.build();
    }
}
