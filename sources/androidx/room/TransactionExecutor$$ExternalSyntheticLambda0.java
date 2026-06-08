package androidx.room;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransactionExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ TransactionExecutor f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f$0;
        TransactionExecutor transactionExecutor = this.f$1;
        try {
            runnable.run();
        } finally {
            transactionExecutor.scheduleNext();
        }
    }
}
