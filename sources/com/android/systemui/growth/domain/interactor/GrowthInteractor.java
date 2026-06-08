package com.android.systemui.growth.domain.interactor;

import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.broadcast.BroadcastSender$$ExternalSyntheticLambda1;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GrowthInteractor extends ExclusiveActivatable {
    public final BroadcastSender broadcastSender;
    public final Lazy deviceEntryInteractor;
    public final String growthAppPackageName;
    public final int growthBroadcastDelayMillis;
    public final String growthReceiverClassName;

    /* JADX INFO: renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            GrowthInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = GrowthInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (FlowCollector) obj;
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.Z$0 = z;
                this.label = 2;
                return flowCollector.emit(unit, this) != coroutineSingletons ? coroutineSingletons : unit;
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                long j = GrowthInteractor.this.growthBroadcastDelayMillis;
                this.L$0 = flowCollector;
                this.Z$0 = z;
                this.label = 1;
                if (DelayKt.delay(j, this) != coroutineSingletons) {
                    this.L$0 = null;
                    this.Z$0 = z;
                    this.label = 2;
                    if (flowCollector.emit(unit, this) != coroutineSingletons) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ GrowthInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            GrowthInteractor growthInteractor = this.this$0;
            String str = growthInteractor.growthReceiverClassName;
            Intent intent = new Intent();
            intent.setAction("com.android.systemui.growth.action.DEVICE_ENTERED_DIRECTLY");
            String str2 = growthInteractor.growthAppPackageName;
            if (str2.length() > 0 && str.length() > 0) {
                intent.setComponent(new ComponentName(str2, str));
            }
            BroadcastSender broadcastSender = growthInteractor.broadcastSender;
            UserHandle userHandle = UserHandle.CURRENT;
            broadcastSender.getClass();
            String strValueOf = String.valueOf(intent);
            BroadcastSender$$ExternalSyntheticLambda1 broadcastSender$$ExternalSyntheticLambda1 = new BroadcastSender$$ExternalSyntheticLambda1(1);
            broadcastSender$$ExternalSyntheticLambda1.f$0 = broadcastSender;
            broadcastSender$$ExternalSyntheticLambda1.f$1 = intent;
            VarHandle.storeStoreFence();
            broadcastSender.sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return Unit.INSTANCE;
        }
    }

    public GrowthInteractor(Resources resources, Lazy lazy, BroadcastSender broadcastSender) {
        this.deviceEntryInteractor = lazy;
        this.broadcastSender = broadcastSender;
        this.growthAppPackageName = resources.getString(R.string.config_growthAppPackageName);
        this.growthReceiverClassName = resources.getString(R.string.config_growthReceiverClassName);
        this.growthBroadcastDelayMillis = resources.getInteger(R.integer.config_growthBroadcastDelayMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.growth.domain.interactor.GrowthInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1 r0 = (com.android.systemui.growth.domain.interactor.GrowthInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1 r0 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L61
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            dagger.Lazy r6 = r5.deviceEntryInteractor
            java.lang.Object r6 = r6.get()
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor r6 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor) r6
            kotlin.Lazy r6 = r6.isDeviceEnteredDirectly$delegate
            java.lang.Object r6 = r6.getValue()
            kotlinx.coroutines.flow.StateFlow r6 = (kotlinx.coroutines.flow.StateFlow) r6
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2 r2 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$2
            r4 = 0
            r2.<init>(r4)
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r6 = kotlinx.coroutines.flow.FlowKt.transformLatest(r6, r2)
            com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3 r2 = new com.android.systemui.growth.domain.interactor.GrowthInteractor$onActivated$3
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r3
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L61
            return r1
        L61:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "isDeviceEnteredDirectly flow completed unexpectedly"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.growth.domain.interactor.GrowthInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
