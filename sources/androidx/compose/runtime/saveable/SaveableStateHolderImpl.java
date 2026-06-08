package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SaveableStateHolderImpl implements SaveableStateHolder {
    public static final SaverKt.AnonymousClass1 Saver = SaverKt.Saver(new SaveableStateHolderImpl$$ExternalSyntheticLambda1(), new SaveableStateHolderImpl$$ExternalSyntheticLambda2());
    public final SaveableStateHolderImpl$$ExternalSyntheticLambda0 canBeSaved;
    public SaveableStateRegistry parentSaveableStateRegistry;
    public final MutableScatterMap registries;
    public final Map savedStates;

    public SaveableStateHolderImpl(Map map) {
        this.savedStates = map;
        long[] jArr = ScatterMapKt.EmptyGroup;
        this.registries = new MutableScatterMap();
        SaveableStateHolderImpl$$ExternalSyntheticLambda0 saveableStateHolderImpl$$ExternalSyntheticLambda0 = new SaveableStateHolderImpl$$ExternalSyntheticLambda0();
        saveableStateHolderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.canBeSaved = saveableStateHolderImpl$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0143  */
    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void SaveableStateProvider(java.lang.Object r9, kotlin.jvm.functions.Function2 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider(java.lang.Object, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }
}
