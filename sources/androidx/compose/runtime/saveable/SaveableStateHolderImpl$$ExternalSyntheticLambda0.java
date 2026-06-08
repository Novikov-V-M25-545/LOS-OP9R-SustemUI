package androidx.compose.runtime.saveable;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SaveableStateHolderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SaveableStateHolderImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SaveableStateRegistry saveableStateRegistry = this.f$0.parentSaveableStateRegistry;
        return Boolean.valueOf(saveableStateRegistry != null ? saveableStateRegistry.canBeSaved(obj) : true);
    }
}
