package androidx.compose.runtime.saveable;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SaveableHolder$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SaveableHolder f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SaveableHolder saveableHolder = this.f$0;
        Saver saver = saveableHolder.saver;
        Object obj = saveableHolder.value;
        if (obj != null) {
            return saver.save(saveableHolder, obj);
        }
        throw new IllegalArgumentException("Value should be initialized");
    }
}
