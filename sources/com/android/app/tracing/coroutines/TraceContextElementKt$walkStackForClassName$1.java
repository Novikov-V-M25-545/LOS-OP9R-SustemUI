package com.android.app.tracing.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.coroutines.TracingKt$$ExternalSyntheticLambda0;
import java.lang.StackWalker;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceContextElementKt$walkStackForClassName$1 implements Function {
    public /* synthetic */ TracingKt$$ExternalSyntheticLambda0 $additionalDropPredicate;
    public /* synthetic */ Ref$ObjectRef $frame;

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.TraceContextElementKt$walkStackForClassName$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ TracingKt$$ExternalSyntheticLambda0 $additionalDropPredicate;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            String className = ((StackWalker.StackFrame) obj).getClassName();
            className.getClass();
            if (className.startsWith("kotlin") || className.startsWith("com.android.app.tracing.")) {
                return true;
            }
            TracingKt$$ExternalSyntheticLambda0 tracingKt$$ExternalSyntheticLambda0 = this.$additionalDropPredicate;
            return tracingKt$$ExternalSyntheticLambda0 != null && ((Boolean) tracingKt$$ExternalSyntheticLambda0.invoke(className)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.TraceContextElementKt$walkStackForClassName$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ Ref$ObjectRef $frame;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            StackWalker.StackFrame stackFrame = (StackWalker.StackFrame) obj;
            this.$frame.element = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(StringsKt.substringAfterLast$default$1(stackFrame.getClassName()), ".", stackFrame.getMethodName());
        }
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TracingKt$$ExternalSyntheticLambda0 tracingKt$$ExternalSyntheticLambda0 = this.$additionalDropPredicate;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$additionalDropPredicate = tracingKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Optional optionalFindFirst = ((Stream) obj).dropWhile(anonymousClass1).findFirst();
        Ref$ObjectRef ref$ObjectRef = this.$frame;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$frame = ref$ObjectRef;
        VarHandle.storeStoreFence();
        optionalFindFirst.ifPresent(anonymousClass2);
        return Unit.INSTANCE;
    }
}
