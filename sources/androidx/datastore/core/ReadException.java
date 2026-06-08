package androidx.datastore.core;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ReadException extends State {
    public final Throwable readException;

    public ReadException(Throwable th, int i) {
        super(i);
        this.readException = th;
    }
}
