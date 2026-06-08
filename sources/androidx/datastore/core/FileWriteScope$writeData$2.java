package androidx.datastore.core;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FileWriteScope$writeData$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ Object $value;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FileWriteScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileWriteScope$writeData$2(FileWriteScope fileWriteScope, Object obj, Continuation continuation) {
        super(1, continuation);
        this.this$0 = fileWriteScope;
        this.$value = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FileWriteScope$writeData$2(this.this$0, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FileWriteScope$writeData$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        java.io.Closeable closeable;
        Throwable th;
        FileOutputStream fileOutputStream;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.this$0.file);
                FileWriteScope fileWriteScope = this.this$0;
                Object obj2 = this.$value;
                try {
                    Serializer serializer = fileWriteScope.serializer;
                    UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream();
                    uncloseableOutputStream.fileOutputStream = fileOutputStream2;
                    VarHandle.storeStoreFence();
                    this.L$0 = fileOutputStream2;
                    this.L$1 = fileOutputStream2;
                    this.label = 1;
                    serializer.writeTo(obj2, uncloseableOutputStream);
                    if (unit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    fileOutputStream = fileOutputStream2;
                    closeable = fileOutputStream;
                } catch (Throwable th2) {
                    closeable = fileOutputStream2;
                    th = th2;
                    throw th;
                }
            } catch (Exception e) {
                if (e instanceof FileNotFoundException) {
                    throw DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(e, this.this$0.file.getParent());
                }
                throw e;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) this.L$1;
            closeable = (java.io.Closeable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(closeable, th);
                    throw th4;
                }
            }
        }
        fileOutputStream.getFD().sync();
        CloseableKt.closeFinally(closeable, null);
        return unit;
    }
}
