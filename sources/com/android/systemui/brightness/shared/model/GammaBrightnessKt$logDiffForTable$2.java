package com.android.systemui.brightness.shared.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class GammaBrightnessKt$logDiffForTable$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $columnName;
    final /* synthetic */ String $columnPrefix;
    final /* synthetic */ TableLogBuffer $tableLogBuffer;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GammaBrightnessKt$logDiffForTable$2(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
        super(3, continuation);
        this.$tableLogBuffer = tableLogBuffer;
        this.$columnPrefix = str;
        this.$columnName = str2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = ((GammaBrightness) obj2).value;
        GammaBrightnessKt$logDiffForTable$2 gammaBrightnessKt$logDiffForTable$2 = new GammaBrightnessKt$logDiffForTable$2(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
        gammaBrightnessKt$logDiffForTable$2.L$0 = (GammaBrightness) obj;
        gammaBrightnessKt$logDiffForTable$2.I$0 = i;
        return gammaBrightnessKt$logDiffForTable$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GammaBrightness gammaBrightness = (GammaBrightness) this.L$0;
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (gammaBrightness == null || gammaBrightness.value != i) {
            TableLogBuffer tableLogBuffer = this.$tableLogBuffer;
            String str = this.$columnPrefix;
            String str2 = this.$columnName;
            Integer num = new Integer(i);
            tableLogBuffer.getClass();
            ((TableLogBufferImpl) tableLogBuffer).logChange(str, str2, num, false);
        }
        GammaBrightness gammaBrightness2 = new GammaBrightness();
        gammaBrightness2.value = i;
        VarHandle.storeStoreFence();
        return gammaBrightness2;
    }
}
