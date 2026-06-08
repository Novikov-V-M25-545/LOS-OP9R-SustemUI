package androidx.fragment.app;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$5 implements Runnable {
    public /* synthetic */ FragmentManagerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.execPendingActions(true);
    }
}
