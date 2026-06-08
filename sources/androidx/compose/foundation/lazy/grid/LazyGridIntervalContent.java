package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.internal.ComposableLambda;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridIntervalContent extends LazyLayoutIntervalContent {
    public static final LazyGridIntervalContent$$ExternalSyntheticLambda0 DefaultSpan = new LazyGridIntervalContent$$ExternalSyntheticLambda0();
    public boolean hasCustomSpans;
    public MutableIntervalList intervals;
    public LazyGridSpanLayoutProvider spanLayoutProvider;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public final MutableIntervalList getIntervals() {
        return this.intervals;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void items(int i, Function1 function1, Function2 function2, Function1 function12, ComposableLambda composableLambda) {
        MutableIntervalList mutableIntervalList = this.intervals;
        Function2 function22 = function2 == null ? DefaultSpan : function2;
        LazyGridInterval lazyGridInterval = new LazyGridInterval();
        lazyGridInterval.key = function1;
        lazyGridInterval.span = function22;
        lazyGridInterval.type = function12;
        lazyGridInterval.item = composableLambda;
        VarHandle.storeStoreFence();
        mutableIntervalList.addInterval(i, lazyGridInterval);
        if (function2 != null) {
            this.hasCustomSpans = true;
        }
    }
}
