package androidx.compose.runtime;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$derivedStateObserver$1 implements DerivedStateObserver {
    public /* synthetic */ ComposerImpl this$0;

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void done() {
        ComposerImpl composerImpl = this.this$0;
        composerImpl.childrenComposing--;
    }

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void start() {
        this.this$0.childrenComposing++;
    }
}
