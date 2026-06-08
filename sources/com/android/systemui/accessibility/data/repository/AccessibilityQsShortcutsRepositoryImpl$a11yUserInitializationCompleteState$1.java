package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.IUserInitializationCompleteCallback;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AccessibilityQsShortcutsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityQsShortcutsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1 = new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(this.this$0, continuation);
        accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1.L$0 = obj;
        return accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        final AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = this.this$0;
        IUserInitializationCompleteCallback iUserInitializationCompleteCallback = new IUserInitializationCompleteCallback.Stub() { // from class: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$callback$1
            public final void onUserInitializationComplete(int i2) {
                LogBuffer logBuffer = accessibilityQsShortcutsRepositoryImpl.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("AccessibilityQsShortcutsRepository", LogLevel.DEBUG, new AccessibilityQsShortcutsRepositoryImpl$$ExternalSyntheticLambda0(3), null);
                ((LogMessageImpl) logMessageObtain).int1 = i2;
                logBuffer.commit(logMessageObtain);
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Integer.valueOf(i2));
            }
        };
        this.this$0.manager.registerUserInitializationCompleteCallback(iUserInitializationCompleteCallback);
        AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl2 = this.this$0;
        AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0 accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0 = new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0();
        accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0.f$0 = accessibilityQsShortcutsRepositoryImpl2;
        accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0.f$1 = iUserInitializationCompleteCallback;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(accessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
