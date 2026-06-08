package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 implements Flow {
    public /* synthetic */ String $combinedLoggingInfo$inlined;
    public /* synthetic */ Flow[] $flowArray$inlined;
    public /* synthetic */ TableLogBuffer $tableLogBuffer$inlined;
    public /* synthetic */ List $this_andAllFlows$inlined;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flowArray;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Boolean[this.$flowArray.length];
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $combinedLoggingInfo$inlined;
        final /* synthetic */ TableLogBuffer $tableLogBuffer$inlined;
        final /* synthetic */ List $this_andAllFlows$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, TableLogBuffer tableLogBuffer, String str, List list) {
            super(3, continuation);
            this.$tableLogBuffer$inlined = tableLogBuffer;
            this.$combinedLoggingInfo$inlined = str;
            this.$this_andAllFlows$inlined = list;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.$tableLogBuffer$inlined, this.$combinedLoggingInfo$inlined, this.$this_andAllFlows$inlined);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean[] boolArr = (Boolean[]) objArr;
                if (boolArr.length == 0) {
                    throw new UnsupportedOperationException("Empty array can't be reduced.");
                }
                Boolean boolValueOf = boolArr[0];
                int length = boolArr.length - 1;
                if (1 <= length) {
                    int i2 = 1;
                    while (true) {
                        boolean zBooleanValue = boolArr[i2].booleanValue();
                        boolean zBooleanValue2 = boolValueOf.booleanValue();
                        TableLogBuffer tableLogBuffer = this.$tableLogBuffer$inlined;
                        String str = (String) ((Pair) this.$this_andAllFlows$inlined.get(i2)).getSecond();
                        tableLogBuffer.getClass();
                        ((TableLogBufferImpl) tableLogBuffer).logChange("", str, zBooleanValue, false);
                        boolValueOf = Boolean.valueOf(zBooleanValue2 && zBooleanValue);
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
                boolean zBooleanValue3 = boolValueOf.booleanValue();
                TableLogBuffer tableLogBuffer2 = this.$tableLogBuffer$inlined;
                String str2 = this.$combinedLoggingInfo$inlined;
                tableLogBuffer2.getClass();
                ((TableLogBufferImpl) tableLogBuffer2).logChange("", str2, zBooleanValue3, false);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flowArray$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flowArray = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(continuation, anonymousClass2, new AnonymousClass3(null, this.$tableLogBuffer$inlined, this.$combinedLoggingInfo$inlined, this.$this_andAllFlows$inlined), flowCollector, flowArr);
        return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : Unit.INSTANCE;
    }
}
