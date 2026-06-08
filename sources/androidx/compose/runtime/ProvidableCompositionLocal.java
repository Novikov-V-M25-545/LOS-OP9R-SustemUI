package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ProvidableCompositionLocal extends CompositionLocal {
    public static final int $stable = 0;

    public ProvidableCompositionLocal(Function0 function0) {
        super(function0);
    }

    private final ValueHolder valueHolderOf(ProvidedValue providedValue) {
        if (!providedValue.isDynamic) {
            Function1 function1 = providedValue.compute;
            return function1 != null ? new ComputedValueHolder(function1) : new StaticValueHolder(providedValue.getEffectiveValue$runtime());
        }
        Object obj = providedValue.providedValue;
        SnapshotMutationPolicy snapshotMutationPolicy = providedValue.mutationPolicy;
        if (snapshotMutationPolicy == null) {
            snapshotMutationPolicy = StructuralEqualityPolicy.INSTANCE;
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = new ParcelableSnapshotMutableState(obj, snapshotMutationPolicy);
        DynamicValueHolder dynamicValueHolder = new DynamicValueHolder();
        dynamicValueHolder.state = parcelableSnapshotMutableState;
        VarHandle.storeStoreFence();
        return dynamicValueHolder;
    }

    public abstract ProvidedValue defaultProvidedValue$runtime(Object obj);

    public final ProvidedValue provides(Object obj) {
        return defaultProvidedValue$runtime(obj);
    }

    public final ProvidedValue providesComputed(Function1 function1) {
        return new ProvidedValue(this, null, false, null, function1, false);
    }

    public final ProvidedValue providesDefault(Object obj) {
        ProvidedValue providedValueDefaultProvidedValue$runtime = defaultProvidedValue$runtime(obj);
        providedValueDefaultProvidedValue$runtime.canOverride = false;
        return providedValueDefaultProvidedValue$runtime;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 androidx.compose.runtime.ValueHolder) = (r5v5 androidx.compose.runtime.ValueHolder), (r5v6 androidx.compose.runtime.ValueHolder) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.compose.runtime.ValueHolder updatedStateOf$runtime(androidx.compose.runtime.ProvidedValue r4, androidx.compose.runtime.ValueHolder r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof androidx.compose.runtime.DynamicValueHolder
            r1 = 0
            if (r0 == 0) goto L16
            boolean r0 = r4.isDynamic
            if (r0 == 0) goto L43
            r1 = r5
            androidx.compose.runtime.DynamicValueHolder r1 = (androidx.compose.runtime.DynamicValueHolder) r1
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = r1.state
            java.lang.Object r0 = r4.getEffectiveValue$runtime()
            r5.setValue(r0)
            goto L43
        L16:
            boolean r0 = r5 instanceof androidx.compose.runtime.StaticValueHolder
            if (r0 == 0) goto L36
            boolean r0 = r4.explicitNull
            if (r0 != 0) goto L22
            java.lang.Object r0 = r4.providedValue
            if (r0 == 0) goto L43
        L22:
            boolean r0 = r4.isDynamic
            if (r0 != 0) goto L43
            java.lang.Object r0 = r4.getEffectiveValue$runtime()
            androidx.compose.runtime.StaticValueHolder r5 = (androidx.compose.runtime.StaticValueHolder) r5
            java.lang.Object r2 = r5.value
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L43
        L34:
            r1 = r5
            goto L43
        L36:
            boolean r0 = r5 instanceof androidx.compose.runtime.ComputedValueHolder
            if (r0 == 0) goto L43
            kotlin.jvm.functions.Function1 r0 = r4.compute
            androidx.compose.runtime.ComputedValueHolder r5 = (androidx.compose.runtime.ComputedValueHolder) r5
            kotlin.jvm.functions.Function1 r2 = r5.compute
            if (r0 != r2) goto L43
            goto L34
        L43:
            if (r1 != 0) goto L4a
            androidx.compose.runtime.ValueHolder r3 = r3.valueHolderOf(r4)
            return r3
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ProvidableCompositionLocal.updatedStateOf$runtime(androidx.compose.runtime.ProvidedValue, androidx.compose.runtime.ValueHolder):androidx.compose.runtime.ValueHolder");
    }
}
