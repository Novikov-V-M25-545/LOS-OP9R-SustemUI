package androidx.datastore.core;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FileStorage {
    public static final Set activeFiles = new LinkedHashSet();
    public static final Object activeFilesLock = new Object();
    public final FileStorage$$ExternalSyntheticLambda0 coordinatorProducer;
    public final Function0 produceFile;
    public final Serializer serializer;

    public FileStorage(Serializer serializer, Function0 function0) {
        FileStorage$$ExternalSyntheticLambda0 fileStorage$$ExternalSyntheticLambda0 = new FileStorage$$ExternalSyntheticLambda0();
        this.serializer = serializer;
        this.coordinatorProducer = fileStorage$$ExternalSyntheticLambda0;
        this.produceFile = function0;
    }
}
