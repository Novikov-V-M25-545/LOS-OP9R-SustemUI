package com.android.systemui.actioncorner.domain.interactor;

import android.os.Bundle;
import android.view.IWindowManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.actioncorner.data.model.ActionCornerRegion;
import com.android.systemui.actioncorner.data.model.ActionCornerState;
import com.android.systemui.actioncorner.data.model.ActionType;
import com.android.systemui.actioncorner.data.repository.ActionCornerRepositoryImpl;
import com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository;
import com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionCornerInteractor extends ExclusiveActivatable {
    public final ActionCornerSettingRepository actionCornerSettingRepository;
    public final CommandQueue commandQueue;
    public final LauncherProxyService launcherProxyService;
    public final WindowManagerLockscreenVisibilityInteractor lockscreenVisibilityInteractor;
    public final PointerDeviceRepositoryImpl pointerDeviceRepository;
    public final ActionCornerRepositoryImpl repository;
    public final UserSetupRepositoryImpl userSetupRepository;
    public final IWindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$1, reason: invalid class name */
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
            ActionCornerInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            anonymousClass2.Z$2 = zBooleanValue3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z && z2 && z3);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements FlowCollector {
        public /* synthetic */ ActionCornerInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ActionType actionType;
            ActionCornerState.ActiveActionCorner activeActionCorner = (ActionCornerState.ActiveActionCorner) obj;
            ActionCornerInteractor actionCornerInteractor = this.this$0;
            ActionCornerRegion actionCornerRegion = activeActionCorner.region;
            int i = activeActionCorner.displayId;
            ActionCornerSettingRepository actionCornerSettingRepository = actionCornerInteractor.actionCornerSettingRepository;
            LauncherProxyService launcherProxyService = actionCornerInteractor.launcherProxyService;
            CommandQueue commandQueue = actionCornerInteractor.commandQueue;
            int iOrdinal = actionCornerRegion.ordinal();
            if (iOrdinal == 0) {
                actionType = (ActionType) actionCornerSettingRepository.topLeftCornerAction.$$delegate_0.getValue();
            } else if (iOrdinal == 1) {
                actionType = (ActionType) actionCornerSettingRepository.topRightCornerAction.$$delegate_0.getValue();
            } else if (iOrdinal == 2) {
                actionType = (ActionType) actionCornerSettingRepository.bottomLeftCornerAction.$$delegate_0.getValue();
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                actionType = (ActionType) actionCornerSettingRepository.bottomRightCornerAction.$$delegate_0.getValue();
            }
            int iOrdinal2 = actionType.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    launcherProxyService.onActionCornerActivated(0, i);
                } else if (iOrdinal2 == 2) {
                    launcherProxyService.onActionCornerActivated(1, i);
                } else if (iOrdinal2 == 3) {
                    commandQueue.toggleNotificationsPanel();
                } else if (iOrdinal2 == 4) {
                    commandQueue.toggleQuickSettingsPanel();
                } else {
                    if (iOrdinal2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    actionCornerInteractor.windowManager.lockNow((Bundle) null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public ActionCornerInteractor(ActionCornerRepositoryImpl actionCornerRepositoryImpl, LauncherProxyService launcherProxyService, ActionCornerSettingRepository actionCornerSettingRepository, PointerDeviceRepositoryImpl pointerDeviceRepositoryImpl, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, UserSetupRepositoryImpl userSetupRepositoryImpl, CommandQueue commandQueue, IWindowManager iWindowManager) {
        this.repository = actionCornerRepositoryImpl;
        this.launcherProxyService = launcherProxyService;
        this.actionCornerSettingRepository = actionCornerSettingRepository;
        this.pointerDeviceRepository = pointerDeviceRepositoryImpl;
        this.lockscreenVisibilityInteractor = windowManagerLockscreenVisibilityInteractor;
        this.userSetupRepository = userSetupRepositoryImpl;
        this.commandQueue = commandQueue;
        this.windowManager = iWindowManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$1 r0 = (com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$1 r0 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r10 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r10
            r0.<init>(r10)
        L1a:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            kotlin.KotlinNothingValueException r9 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8f
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl r10 = r9.pointerDeviceRepository
            kotlinx.coroutines.flow.Flow r10 = r10.isAnyPointerDeviceConnected
            com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository r2 = r9.actionCornerSettingRepository
            kotlinx.coroutines.flow.Flow r2 = r2.isAnyActionConfigured
            com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl r5 = r9.userSetupRepository
            kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.isUserSetUp
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$2 r6 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$2
            r7 = 4
            r8 = 0
            r6.<init>(r7, r8)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r10 = kotlinx.coroutines.flow.FlowKt.combine(r10, r2, r5, r6)
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(r10)
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$flatMapLatest$1 r2 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$flatMapLatest$1
            r2.<init>(r8, r9)
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r10 = kotlinx.coroutines.flow.FlowKt.transformLatest(r10, r2)
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$flatMapLatest$2 r2 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$flatMapLatest$2
            r2.<init>(r8, r9)
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest r10 = kotlinx.coroutines.flow.FlowKt.transformLatest(r10, r2)
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(r10)
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$5 r2 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$5
            r2.<init>()
            r2.this$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$filterIsInstance$1$2 r9 = new com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$$inlined$filterIsInstance$1$2
            r9.<init>()
            r9.$this_unsafeFlow = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r9 = r10.collect(r9, r0)
            if (r9 != r1) goto L8a
            goto L8c
        L8a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L8c:
            if (r9 != r1) goto L8f
            return r1
        L8f:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
