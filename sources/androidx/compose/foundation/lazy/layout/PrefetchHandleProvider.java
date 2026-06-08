package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.MonotonicTimeSource;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrefetchHandleProvider {
    public PrefetchScheduler executor;
    public boolean isStateActive;
    public LazyLayoutItemContentFactory itemContentFactory;
    public SubcomposeLayoutState subcomposeLayoutState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HandleAndRequestImpl implements LazyLayoutPrefetchState.PrefetchHandle {
        public long availableTimeNanos;
        public long elapsedTimeNanos;
        public boolean hasResolvedNestedPrefetches;
        public final int index;
        public boolean isApplied;
        public boolean isCanceled;
        public boolean isMeasured;
        public boolean isUrgent;
        public Object keyUsedForComposition;
        public NestedPrefetchController nestedPrefetchController;
        public final Function1 onItemPremeasured;
        public SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition;
        public SubcomposeLayoutState.PrecomposedSlotHandle precomposeHandle;
        public final PrefetchMetrics prefetchMetrics;
        public Constraints premeasureConstraints;
        public long startTime;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NestedPrefetchController {
            public boolean executedNestedPrefetch;
            public int requestIndex;
            public List[] requestsByState;
            public int stateIndex;
            public List states;
            public /* synthetic */ HandleAndRequestImpl this$0;
        }

        public HandleAndRequestImpl(int i, PrefetchMetrics prefetchMetrics, Function1 function1) {
            this.index = i;
            this.prefetchMetrics = prefetchMetrics;
            this.onItemPremeasured = function1;
            int i2 = MonotonicTimeSource.$r8$clinit;
            this.startTime = System.nanoTime() - MonotonicTimeSource.zero;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void cancel() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            cleanUp();
        }

        public final void cleanUp() {
            SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition = this.pausedPrecomposition;
            if (pausedPrecomposition != null) {
                pausedPrecomposition.cancel();
            }
            this.pausedPrecomposition = null;
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle != null) {
                precomposedSlotHandle.dispose();
            }
            this.precomposeHandle = null;
            this.nestedPrefetchController = null;
        }

        public final boolean execute(AndroidPrefetchScheduler.PrefetchRequestScopeImpl prefetchRequestScopeImpl) {
            boolean zExecuteRequest;
            if (!PrefetchHandleProvider.this.isStateActive) {
                return false;
            }
            if (this.isUrgent) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zExecuteRequest = executeRequest(prefetchRequestScopeImpl);
                } finally {
                    Trace.endSection();
                }
            } else {
                zExecuteRequest = executeRequest(prefetchRequestScopeImpl);
            }
            Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
            return zExecuteRequest;
        }

        /* JADX WARN: Removed duplicated region for block: B:137:0x02b9  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x02ce  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0160  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01c0  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01c4  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean executeRequest(androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.PrefetchRequestScopeImpl r20) {
            /*
                Method dump skipped, instruction units count: 857
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl.executeRequest(androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$PrefetchRequestScopeImpl):boolean");
        }

        public final boolean isComposed() {
            SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition;
            return this.isApplied || ((pausedPrecomposition = this.pausedPrecomposition) != null && pausedPrecomposition.isComplete());
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void markAsUrgent() {
            this.isUrgent = true;
        }

        /* JADX INFO: renamed from: performMeasure-BRTryo0, reason: not valid java name */
        public final void m170performMeasureBRTryo0(long j) {
            if (this.isCanceled) {
                InlineClassHelperKt.throwIllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.isMeasured) {
                InlineClassHelperKt.throwIllegalArgumentException("Request was already measured!");
            }
            this.isMeasured = true;
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle == null) {
                InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("performComposition() must be called before performMeasure()");
                throw new KotlinNothingValueException();
            }
            int placeablesCount = precomposedSlotHandle.getPlaceablesCount();
            for (int i = 0; i < placeablesCount; i++) {
                precomposedSlotHandle.mo562premeasure0kLqBqw(i, j);
            }
        }

        public final NestedPrefetchController resolveNestedPrefetchStates() {
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle == null) {
                InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("Should precompose before resolving nested prefetch states");
                throw new KotlinNothingValueException();
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 = new PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0();
            prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            precomposedSlotHandle.traverseDescendants(prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0);
            List list = (List) ref$ObjectRef.element;
            if (list == null) {
                return null;
            }
            NestedPrefetchController nestedPrefetchController = new NestedPrefetchController();
            nestedPrefetchController.this$0 = this;
            nestedPrefetchController.states = list;
            nestedPrefetchController.requestsByState = new List[list.size()];
            if (!list.isEmpty()) {
                VarHandle.storeStoreFence();
                return nestedPrefetchController;
            }
            InlineClassHelperKt.throwIllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
            VarHandle.storeStoreFence();
            return nestedPrefetchController;
        }

        public final boolean shouldExecute(long j, long j2) {
            if (this.isUrgent) {
                j2 = 0;
            }
            return j > j2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
            sb.append(this.index);
            sb.append(", constraints = ");
            sb.append(this.premeasureConstraints);
            sb.append(", isComposed = ");
            sb.append(isComposed());
            sb.append(", isMeasured = ");
            sb.append(this.isMeasured);
            sb.append(", isCanceled = ");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isCanceled, " }");
        }

        public final void updateElapsedAndAvailableTime() {
            int i = MonotonicTimeSource.$r8$clinit;
            long jNanoTime = System.nanoTime() - MonotonicTimeSource.zero;
            long j = this.startTime;
            DurationUnit durationUnit = DurationUnit.NANOSECONDS;
            long duration = 0;
            if (((j - 1) | 1) == Long.MAX_VALUE) {
                if (jNanoTime == j) {
                    int i2 = Duration.$r8$clinit;
                } else {
                    duration = Duration.m2667unaryMinusUwyO8pc(j < 0 ? Duration.NEG_INFINITE : Duration.INFINITE);
                }
            } else if (((jNanoTime - 1) | 1) == Long.MAX_VALUE) {
                duration = jNanoTime < 0 ? Duration.NEG_INFINITE : Duration.INFINITE;
            } else {
                long j2 = jNanoTime - j;
                if (((~(j2 ^ j)) & (j2 ^ jNanoTime)) < 0) {
                    DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
                    if (durationUnit.compareTo(durationUnit2) < 0) {
                        long jConvert = durationUnit.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit2.getTimeUnit$kotlin_stdlib());
                        long j3 = (jNanoTime / jConvert) - (j / jConvert);
                        long j4 = (jNanoTime % jConvert) - (j % jConvert);
                        int i3 = Duration.$r8$clinit;
                        duration = Duration.m2662plusLRDsOJo(DurationKt.toDuration(j3, durationUnit2), DurationKt.toDuration(j4, durationUnit));
                    } else {
                        duration = Duration.m2667unaryMinusUwyO8pc(j2 < 0 ? Duration.NEG_INFINITE : Duration.INFINITE);
                    }
                } else {
                    duration = DurationKt.toDuration(j2, durationUnit);
                }
            }
            long j5 = duration >> 1;
            int i4 = Duration.$r8$clinit;
            long j6 = (1 & ((int) duration)) == 0 ? j5 : j5 > 9223372036854L ? Long.MAX_VALUE : j5 < -9223372036854L ? Long.MIN_VALUE : j5 * ((long) 1000000);
            this.elapsedTimeNanos = j6;
            long j7 = this.availableTimeNanos - j6;
            this.availableTimeNanos = j7;
            this.startTime = jNanoTime;
            Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j7);
        }
    }
}
