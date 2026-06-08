package com.android.systemui.education.domain.interactor;

import com.android.systemui.education.data.model.GestureEduModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContextualEducationInteractor$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(((GestureEduModel) obj).signalCount == ((GestureEduModel) obj2).signalCount);
    }
}
