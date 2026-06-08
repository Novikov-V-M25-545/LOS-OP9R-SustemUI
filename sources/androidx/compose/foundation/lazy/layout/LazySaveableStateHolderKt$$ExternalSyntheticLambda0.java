package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazySaveableStateHolderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SaveableStateRegistry f$0;
    public /* synthetic */ SaveableStateHolderImpl f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new LazySaveableStateHolder(this.f$0, MapsKt.emptyMap(), this.f$1);
    }
}
