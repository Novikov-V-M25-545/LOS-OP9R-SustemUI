package com.android.systemui.brightness.domain.interactor;

import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import com.android.systemui.brightness.shared.model.GammaBrightness;
import com.android.systemui.brightness.shared.model.GammaBrightnessKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenBrightnessInteractor {
    public final ReadonlyStateFlow brightnessOverriddenByWindow;
    public final ReadonlyStateFlow gammaBrightness;
    public final ReadonlyStateFlow isAutoBrightnessEnabledFlow;
    public final ScreenBrightnessDisplayManagerRepository screenBrightnessRepository;

    public ScreenBrightnessInteractor(ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer) {
        this.screenBrightnessRepository = screenBrightnessDisplayManagerRepository;
        SafeFlow safeFlowM943logDiffForTableGAU2kQA = GammaBrightnessKt.m943logDiffForTableGAU2kQA(FlowKt.combine(screenBrightnessDisplayManagerRepository.linearBrightness, screenBrightnessDisplayManagerRepository.minLinearBrightness, screenBrightnessDisplayManagerRepository.maxLinearBrightness, new ScreenBrightnessInteractor$gammaBrightness$1$1(this, null)), tableLogBuffer);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        GammaBrightness gammaBrightness = new GammaBrightness();
        gammaBrightness.value = 0;
        VarHandle.storeStoreFence();
        this.gammaBrightness = FlowKt.stateIn(safeFlowM943logDiffForTableGAU2kQA, coroutineScope, startedWhileSubscribedWhileSubscribed, gammaBrightness);
        this.brightnessOverriddenByWindow = screenBrightnessDisplayManagerRepository.isBrightnessOverriddenByWindow;
        this.isAutoBrightnessEnabledFlow = screenBrightnessDisplayManagerRepository.isAutoBrightnessEnabledFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: setBrightness-saDbZGg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m939setBrightnesssaDbZGg(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setBrightness$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setBrightness$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.L$0
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r4 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            r2 = 65535(0xffff, float:9.1834E-41)
            int r6 = kotlin.ranges.RangesKt.coerceIn(r5, r6, r2)
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r2 = r4.screenBrightnessRepository
            r0.L$0 = r2
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.m941toLinearBrightnesskRMD4pI(r6, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r4 = r2
        L4e:
            com.android.systemui.brightness.shared.model.LinearBrightness r6 = (com.android.systemui.brightness.shared.model.LinearBrightness) r6
            float r5 = r6.floatValue
            kotlinx.coroutines.channels.BufferedChannel r4 = r4.apiQueue
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod$Permanent r6 = new com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod$Permanent
            r6.<init>()
            r6.value = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.mo2676trySendJP2dKIU(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor.m939setBrightnesssaDbZGg(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: setTemporaryBrightness-saDbZGg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m940setTemporaryBrightnesssaDbZGg(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setTemporaryBrightness$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setTemporaryBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setTemporaryBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setTemporaryBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$setTemporaryBrightness$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.L$0
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r4 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            r2 = 65535(0xffff, float:9.1834E-41)
            int r6 = kotlin.ranges.RangesKt.coerceIn(r5, r6, r2)
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r2 = r4.screenBrightnessRepository
            r0.L$0 = r2
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.m941toLinearBrightnesskRMD4pI(r6, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r4 = r2
        L4e:
            com.android.systemui.brightness.shared.model.LinearBrightness r6 = (com.android.systemui.brightness.shared.model.LinearBrightness) r6
            float r5 = r6.floatValue
            kotlinx.coroutines.channels.BufferedChannel r4 = r4.apiQueue
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod$Temporary r6 = new com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod$Temporary
            r6.<init>()
            r6.value = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.mo2676trySendJP2dKIU(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor.m940setTemporaryBrightnesssaDbZGg(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: toLinearBrightness-kRMD4pI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m941toLinearBrightnesskRMD4pI(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$toLinearBrightness$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$toLinearBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$toLinearBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$toLinearBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor$toLinearBrightness$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.I$0 = r5
            r0.label = r3
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r4 = r4.screenBrightnessRepository
            java.lang.Object r6 = r4.getMinMaxLinearBrightness(r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r4 = r6.getFirst()
            com.android.systemui.brightness.shared.model.LinearBrightness r4 = (com.android.systemui.brightness.shared.model.LinearBrightness) r4
            float r4 = r4.floatValue
            java.lang.Object r6 = r6.getSecond()
            com.android.systemui.brightness.shared.model.LinearBrightness r6 = (com.android.systemui.brightness.shared.model.LinearBrightness) r6
            float r6 = r6.floatValue
            float r4 = com.android.settingslib.display.BrightnessUtils.convertGammaToLinearFloat(r5, r4, r6)
            com.android.systemui.brightness.shared.model.LinearBrightness r4 = com.android.systemui.brightness.shared.model.LinearBrightness.m944boximpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor.m941toLinearBrightnesskRMD4pI(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
