package androidx.compose.runtime.saveable;

import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ReferentialEqualityPolicy;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.snapshots.SnapshotMutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SaveableHolder implements RememberObserver {
    public SaveableStateRegistryImpl.AnonymousClass3 entry;
    public Object[] inputs;
    public String key;
    public SaveableStateRegistry registry;
    public Saver saver;
    public Object value;
    public SaveableHolder$$ExternalSyntheticLambda0 valueProvider;

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = this.entry;
        if (anonymousClass3 != null) {
            anonymousClass3.unregister();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = this.entry;
        if (anonymousClass3 != null) {
            anonymousClass3.unregister();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        register$1();
    }

    public final void register$1() {
        String strGenerateCannotBeSavedErrorMessage;
        SaveableHolder$$ExternalSyntheticLambda0 saveableHolder$$ExternalSyntheticLambda0 = this.valueProvider;
        SaveableStateRegistry saveableStateRegistry = this.registry;
        if (this.entry != null) {
            throw new IllegalArgumentException(("entry(" + this.entry + ") is not null").toString());
        }
        if (saveableStateRegistry != null) {
            Object objInvoke = saveableHolder$$ExternalSyntheticLambda0.invoke();
            if (objInvoke == null || saveableStateRegistry.canBeSaved(objInvoke)) {
                this.entry = saveableStateRegistry.registerProvider(this.key, saveableHolder$$ExternalSyntheticLambda0);
                return;
            }
            if (objInvoke instanceof SnapshotMutableState) {
                SnapshotMutableState snapshotMutableState = (SnapshotMutableState) objInvoke;
                if (snapshotMutableState.getPolicy() == NeverEqualPolicy.INSTANCE || snapshotMutableState.getPolicy() == StructuralEqualityPolicy.INSTANCE || snapshotMutableState.getPolicy() == ReferentialEqualityPolicy.INSTANCE) {
                    strGenerateCannotBeSavedErrorMessage = "MutableState containing " + snapshotMutableState.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strGenerateCannotBeSavedErrorMessage = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strGenerateCannotBeSavedErrorMessage = RememberSaveableKt.generateCannotBeSavedErrorMessage(objInvoke);
            }
            throw new IllegalArgumentException(strGenerateCannotBeSavedErrorMessage);
        }
    }
}
