package okio;

import java.io.InputStream;
import java.lang.invoke.VarHandle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Okio {
    public static final RealBufferedSource buffer(Source source) {
        RealBufferedSource realBufferedSource = new RealBufferedSource();
        realBufferedSource.source = source;
        realBufferedSource.bufferField = new Buffer();
        VarHandle.storeStoreFence();
        return realBufferedSource;
    }

    public static final InputStreamSource source(InputStream inputStream) {
        int i = Okio__JvmOkioKt.$r8$clinit;
        Timeout timeout = new Timeout();
        InputStreamSource inputStreamSource = new InputStreamSource();
        inputStreamSource.input = inputStream;
        inputStreamSource.timeout = timeout;
        VarHandle.storeStoreFence();
        return inputStreamSource;
    }
}
