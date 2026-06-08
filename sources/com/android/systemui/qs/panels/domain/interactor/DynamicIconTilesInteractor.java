package com.android.systemui.qs.panels.domain.interactor;

import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DynamicIconTilesInteractor extends ExclusiveActivatable {
    public CurrentTilesInteractor currentTilesInteractor;
    public IconTilesInteractor iconTilesInteractor;
    public LogBuffer logBuffer;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$1, reason: invalid class name */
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
            DynamicIconTilesInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = DynamicIconTilesInteractor.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass5 anonymousClass5 = (AnonymousClass5) create((Set) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass5.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set = (Set) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = DynamicIconTilesInteractor.this.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("RemovedTiles", LogLevel.DEBUG, new DynamicIconTilesInteractor$$ExternalSyntheticLambda0(), null);
            ((LogMessageImpl) logMessageObtain).str1 = set.toString();
            logBuffer.commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements FlowCollector {
        public /* synthetic */ DynamicIconTilesInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            QSPreferencesRepository qSPreferencesRepository = this.this$0.iconTilesInteractor.preferencesInteractor.repo;
            SharedPreferences sharedPrefs = qSPreferencesRepository.getSharedPrefs(qSPreferencesRepository.userRepository.getSelectedUserInfo().id);
            QSPreferencesRepository.writeLargeTileSpecs(sharedPrefs, SetsKt.minus(qSPreferencesRepository.getLargeTilesSpecs(sharedPrefs), (Iterable) obj));
            QSPreferencesRepository.setLargeTilesDefault(sharedPrefs, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$1 r0 = (com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$1 r0 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r7 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r7
            r0.<init>(r7)
        L1a:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L82
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor r7 = r6.currentTilesInteractor
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r7 = (com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl) r7
            kotlinx.coroutines.flow.Flow r7 = r7.userAndTiles
            kotlinx.coroutines.flow.SafeFlow r7 = com.android.systemui.util.kotlin.FlowKt.pairwise(r7)
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1 r2 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1
            r2.<init>(r4)
            r2.$this_unsafeTransform$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1 r7 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1
            r5 = 0
            r7.<init>(r5)
            r7.$this_unsafeTransform$inlined = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1 r2 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$$inlined$map$1
            r2.<init>(r3)
            r2.$this_unsafeTransform$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$5 r7 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$5
            r5 = 0
            r7.<init>(r5)
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 r7 = kotlinx.coroutines.flow.FlowKt.onEach(r2, r7)
            com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$6 r2 = new com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor$onActivated$6
            r2.<init>()
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L82
            return r1
        L82:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
