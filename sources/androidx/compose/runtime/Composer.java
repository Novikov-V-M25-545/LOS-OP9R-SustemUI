package androidx.compose.runtime;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.tooling.CompositionData;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Composer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Composer$Companion$Empty$1 Empty = new Composer$Companion$Empty$1();

        public final Object getEmpty() {
            return Empty;
        }
    }

    void apply(Object obj, Function2 function2);

    ComposerImpl.CompositionContextImpl buildContext();

    boolean changed(Object obj);

    default boolean changed(boolean z) {
        return changed(z);
    }

    default boolean changedInstance(Object obj) {
        return changed(obj);
    }

    void collectParameterInformation();

    Object consume(CompositionLocal compositionLocal);

    void createNode(Function0 function0);

    void deactivateToEndGroup(boolean z);

    void endDefaults();

    void endMovableGroup();

    void endNode();

    void endProvider();

    void endProviders();

    void endReplaceGroup();

    void endReplaceableGroup();

    ScopeUpdateScope endRestartGroup();

    void endReusableGroup();

    Applier getApplier();

    CoroutineContext getApplyCoroutineContext();

    long getCompositeKeyHashCode();

    CompositionData getCompositionData();

    default int getCompoundKeyHash() {
        return Long.hashCode(getCompositeKeyHashCode());
    }

    CompositionLocalMap getCurrentCompositionLocalMap();

    boolean getDefaultsInvalid();

    boolean getInserting();

    RecomposeScopeImpl getRecomposeScope();

    boolean getSkipping();

    void insertMovableContent(MovableContent movableContent, Object obj);

    Object joinKey(Object obj, Object obj2);

    void recordSideEffect(Function0 function0);

    void recordUsed(RecomposeScopeImpl recomposeScopeImpl);

    Object rememberedValue();

    boolean shouldExecute(boolean z, int i);

    void skipToGroupEnd();

    void startDefaults();

    void startMovableGroup(int i, Object obj);

    void startNode();

    void startProvider(ProvidedValue providedValue);

    void startProviders(ProvidedValue[] providedValueArr);

    void startReplaceGroup(int i);

    void startReplaceableGroup();

    Composer startRestartGroup(int i);

    void startReusableGroup(Object obj);

    void startReusableNode();

    void updateRememberedValue(Object obj);

    void useNode();

    default boolean changed(int i) {
        return changed(i);
    }

    default boolean changed(float f) {
        return changed(f);
    }

    default boolean changed(long j) {
        return changed(j);
    }
}
