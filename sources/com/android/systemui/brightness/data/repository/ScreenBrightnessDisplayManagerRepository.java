package com.android.systemui.brightness.data.repository;

import android.hardware.display.DisplayManager;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.brightness.shared.model.LinearBrightness;
import com.android.systemui.brightness.shared.model.LinearBrightnessKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenBrightnessDisplayManagerRepository {
    public final BufferedChannel apiQueue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    public final CoroutineContext backgroundContext;
    public final ReadonlyStateFlow brightnessInfo;
    public final int displayId;
    public final DisplayManager displayManager;
    public final ReadonlyStateFlow isAutoBrightnessEnabledFlow;
    public final ReadonlyStateFlow isBrightnessOverriddenByWindow;
    public final ReadonlyStateFlow linearBrightness;
    public final LogBuffer logBuffer;
    public final ReadonlyStateFlow maxLinearBrightness;
    public final ReadonlyStateFlow minLinearBrightness;
    public final SystemSettingsImpl systemSettings;

    /* JADX INFO: renamed from: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenBrightnessDisplayManagerRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
        
            if (r10 == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005f -> B:20:0x0062). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SetBrightnessMethod {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Permanent implements SetBrightnessMethod {
            public float value;

            public final boolean equals(Object obj) {
                return (obj instanceof Permanent) && Float.compare(this.value, ((Permanent) obj).value) == 0;
            }

            @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod
            /* JADX INFO: renamed from: getValue--foLk1o */
            public final float mo938getValuefoLk1o() {
                return this.value;
            }

            public final int hashCode() {
                return Float.hashCode(this.value);
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Permanent(value=", LinearBrightness.m945toStringimpl(this.value), ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Temporary implements SetBrightnessMethod {
            public float value;

            public final boolean equals(Object obj) {
                return (obj instanceof Temporary) && Float.compare(this.value, ((Temporary) obj).value) == 0;
            }

            @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod
            /* JADX INFO: renamed from: getValue--foLk1o */
            public final float mo938getValuefoLk1o() {
                return this.value;
            }

            public final int hashCode() {
                return Float.hashCode(this.value);
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Temporary(value=", LinearBrightness.m945toStringimpl(this.value), ")");
            }
        }

        /* JADX INFO: renamed from: getValue--foLk1o, reason: not valid java name */
        float mo938getValuefoLk1o();
    }

    /* JADX INFO: renamed from: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06081(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ScreenBrightnessDisplayManagerRepository.this.getMinMaxLinearBrightness(this);
        }
    }

    public ScreenBrightnessDisplayManagerRepository(int i, DisplayManager displayManager, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, CoroutineScope coroutineScope, CoroutineContext coroutineContext, SystemSettingsImpl systemSettingsImpl) {
        this.displayId = i;
        this.displayManager = displayManager;
        this.logBuffer = logBuffer;
        this.backgroundContext = coroutineContext;
        this.systemSettings = systemSettingsImpl;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, coroutineContext, null, new AnonymousClass1(null), 5);
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenBrightnessDisplayManagerRepository$brightnessInfo$1(this, null)), new ScreenBrightnessDisplayManagerRepository$brightnessInfo$2(2, null));
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$1 screenBrightnessDisplayManagerRepository$special$$inlined$map$1 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$1();
        screenBrightnessDisplayManagerRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        screenBrightnessDisplayManagerRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(screenBrightnessDisplayManagerRepository$special$$inlined$map$1, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.brightnessInfo = readonlyStateFlowStateIn;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(readonlyStateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$2 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(0);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        VarHandle.storeStoreFence();
        this.minLinearBrightness = FlowKt.stateIn(LinearBrightnessKt.m946logDiffForTableCVGC8U(screenBrightnessDisplayManagerRepository$special$$inlined$map$2, tableLogBuffer, "min"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), LinearBrightness.m944boximpl(0.0f));
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull2 = FlowKt.filterNotNull(readonlyStateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$22 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(1);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$22.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull2;
        VarHandle.storeStoreFence();
        this.maxLinearBrightness = FlowKt.stateIn(LinearBrightnessKt.m946logDiffForTableCVGC8U(screenBrightnessDisplayManagerRepository$special$$inlined$map$22, tableLogBuffer, "max"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), LinearBrightness.m944boximpl(1.0f));
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull3 = FlowKt.filterNotNull(readonlyStateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$23 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(2);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$23.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull3;
        VarHandle.storeStoreFence();
        this.linearBrightness = FlowKt.stateIn(LinearBrightnessKt.m946logDiffForTableCVGC8U(screenBrightnessDisplayManagerRepository$special$$inlined$map$23, tableLogBuffer, "brightness"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), LinearBrightness.m944boximpl(0.0f));
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull4 = FlowKt.filterNotNull(readonlyStateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$24 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(3);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$24.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull4;
        VarHandle.storeStoreFence();
        this.isBrightnessOverriddenByWindow = FlowKt.stateIn(screenBrightnessDisplayManagerRepository$special$$inlined$map$24, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.isAutoBrightnessEnabledFlow = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(isAutoBrightnessEnabled()));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getMinMaxLinearBrightness(kotlin.coroutines.jvm.internal.ContinuationImpl r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.C06081
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1 r0 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.C06081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1 r0 = new com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r4.brightnessInfo
            kotlinx.coroutines.flow.StateFlow r5 = r5.$$delegate_0
            java.lang.Object r5 = r5.getValue()
            android.hardware.display.BrightnessInfo r5 = (android.hardware.display.BrightnessInfo) r5
            if (r5 != 0) goto L51
            r0.label = r3
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$brightnessInfoValue$2 r5 = new com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$brightnessInfoValue$2
            r2 = 0
            r5.<init>(r4, r2)
            kotlin.coroutines.CoroutineContext r4 = r4.backgroundContext
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            android.hardware.display.BrightnessInfo r5 = (android.hardware.display.BrightnessInfo) r5
        L51:
            if (r5 == 0) goto L56
            float r4 = r5.brightnessMinimum
            goto L57
        L56:
            r4 = 0
        L57:
            if (r5 == 0) goto L5c
            float r5 = r5.brightnessMaximum
            goto L5e
        L5c:
            r5 = 1065353216(0x3f800000, float:1.0)
        L5e:
            com.android.systemui.brightness.shared.model.LinearBrightness r4 = com.android.systemui.brightness.shared.model.LinearBrightness.m944boximpl(r4)
            com.android.systemui.brightness.shared.model.LinearBrightness r5 = com.android.systemui.brightness.shared.model.LinearBrightness.m944boximpl(r5)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.getMinMaxLinearBrightness(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean isAutoBrightnessEnabled() {
        return this.systemSettings.getInt(1, "screen_brightness_mode") != 0;
    }
}
