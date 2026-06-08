package androidx.compose.runtime.saveable;

import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RememberSaveableKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SaveableHolder f$0;
    public /* synthetic */ Saver f$1;
    public /* synthetic */ SaveableStateRegistry f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object[] f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        SaveableHolder saveableHolder = this.f$0;
        Saver saver = this.f$1;
        SaveableStateRegistry saveableStateRegistry = this.f$2;
        String str = this.f$3;
        Object obj = this.f$4;
        Object[] objArr = this.f$5;
        boolean z2 = true;
        if (saveableHolder.registry != saveableStateRegistry) {
            saveableHolder.registry = saveableStateRegistry;
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(saveableHolder.key, str)) {
            z2 = z;
        } else {
            saveableHolder.key = str;
        }
        saveableHolder.saver = saver;
        saveableHolder.value = obj;
        saveableHolder.inputs = objArr;
        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = saveableHolder.entry;
        if (anonymousClass3 != null && z2) {
            anonymousClass3.unregister();
            saveableHolder.entry = null;
            saveableHolder.register$1();
        }
        return Unit.INSTANCE;
    }
}
