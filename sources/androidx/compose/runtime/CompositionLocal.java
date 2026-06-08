package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CompositionLocal {
    public static final int $stable = 0;
    private final ValueHolder defaultValueHolder;

    public CompositionLocal(Function0 function0) {
        LazyValueHolder lazyValueHolder = new LazyValueHolder();
        lazyValueHolder.current$delegate = LazyKt__LazyJVMKt.lazy(function0);
        VarHandle.storeStoreFence();
        this.defaultValueHolder = lazyValueHolder;
    }

    public final Object getCurrent(Composer composer, int i) {
        return composer.consume(this);
    }

    public ValueHolder getDefaultValueHolder$runtime() {
        return this.defaultValueHolder;
    }

    public static /* synthetic */ void getCurrent$annotations() {
    }
}
