package com.android.systemui.statusbar.pipeline.airplane.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AirplaneModeInteractor {
    public final AirplaneModeRepositoryImpl airplaneModeRepository;
    public final ReadonlyStateFlow isAirplaneMode;
    public final AirplaneModeInteractor$special$$inlined$map$1 isForceHidden;
    public final MobileConnectionsRepository mobileConnectionsRepository;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SetResult {
        public static final /* synthetic */ SetResult[] $VALUES;
        public static final SetResult BLOCKED_BY_ECM;
        public static final SetResult SUCCESS;

        static {
            SetResult setResult = new SetResult("SUCCESS", 0);
            SUCCESS = setResult;
            SetResult setResult2 = new SetResult("BLOCKED_BY_ECM", 1);
            BLOCKED_BY_ECM = setResult2;
            SetResult[] setResultArr = {setResult, setResult2};
            $VALUES = setResultArr;
            EnumEntriesKt.enumEntries(setResultArr);
        }

        public static SetResult valueOf(String str) {
            return (SetResult) Enum.valueOf(SetResult.class, str);
        }

        public static SetResult[] values() {
            return (SetResult[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AirplaneModeInteractor.this.setIsAirplaneMode(false, this);
        }
    }

    public AirplaneModeInteractor(AirplaneModeRepositoryImpl airplaneModeRepositoryImpl, ConnectivityRepositoryImpl connectivityRepositoryImpl, MobileConnectionsRepository mobileConnectionsRepository) {
        this.airplaneModeRepository = airplaneModeRepositoryImpl;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.isAirplaneMode = airplaneModeRepositoryImpl.isAirplaneMode;
        ReadonlyStateFlow readonlyStateFlow = connectivityRepositoryImpl.forceHiddenSlots;
        AirplaneModeInteractor$special$$inlined$map$1 airplaneModeInteractor$special$$inlined$map$1 = new AirplaneModeInteractor$special$$inlined$map$1();
        airplaneModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isForceHidden = airplaneModeInteractor$special$$inlined$map$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r5.airplaneModeRepository.setIsAirplaneMode(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object setIsAirplaneMode(boolean r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1 r0 = (com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1 r0 = new com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$setIsAirplaneMode$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            boolean r6 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.Z$0 = r6
            r0.label = r4
            com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository r7 = r5.mobileConnectionsRepository
            java.lang.Object r7 = r7.isInEcmMode(r0)
            if (r7 != r1) goto L48
            goto L5f
        L48:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L53
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r5 = com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult.BLOCKED_BY_ECM
            return r5
        L53:
            r0.Z$0 = r6
            r0.label = r3
            com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl r5 = r5.airplaneModeRepository
            java.lang.Object r5 = r5.setIsAirplaneMode(r6, r0)
            if (r5 != r1) goto L60
        L5f:
            return r1
        L60:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r5 = com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult.SUCCESS
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.setIsAirplaneMode(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
