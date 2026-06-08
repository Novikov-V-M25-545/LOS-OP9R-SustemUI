package androidx.compose.runtime.saveable;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SaveableStateRegistryWrapper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SaveableStateRegistryWrapper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SaveableStateRegistryWrapper saveableStateRegistryWrapper = this.f$0;
        MapsKt.emptyMap().isEmpty();
        Bundle bundleBundleOf = BundleKt.bundleOf((Pair[]) Arrays.copyOf(new Pair[0], 0));
        saveableStateRegistryWrapper.controller.performSave(bundleBundleOf);
        if (bundleBundleOf.isEmpty()) {
            return null;
        }
        return bundleBundleOf;
    }
}
