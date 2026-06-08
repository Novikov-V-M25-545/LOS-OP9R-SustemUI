package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperStateRepository {
    public final StateFlowImpl _state;
    public final CoroutineDispatcher backgroundDispatcher;
    public final FocusedDisplayRepository focusedDisplayRepository;
    public final InputManager inputManager;
    public final ReadonlyStateFlow state;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShortcutHelperStateRepository.this.show(null, this);
        }
    }

    public ShortcutHelperStateRepository(InputManager inputManager, CoroutineDispatcher coroutineDispatcher, FocusedDisplayRepository focusedDisplayRepository) {
        this.inputManager = inputManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.focusedDisplayRepository = focusedDisplayRepository;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(ShortcutHelperState.Inactive.INSTANCE);
        this._state = stateFlowImplMutableStateFlow;
        this.state = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public final void hide() {
        StateFlowImpl stateFlowImpl = this._state;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, ShortcutHelperState.Inactive.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object show(java.lang.Integer r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$show$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r6 = (kotlinx.coroutines.flow.MutableStateFlow) r6
            java.lang.Object r0 = r0.L$0
            java.lang.Integer r0 = (java.lang.Integer) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5b
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.StateFlowImpl r7 = r5._state
            if (r6 == 0) goto L43
            int r6 = r6.intValue()
            goto L64
        L43:
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2 r2 = new com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository$findPhysicalKeyboardId$2
            r2.<init>(r5, r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            r4 = r7
            r7 = r6
            r6 = r4
        L5b:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r4 = r7
            r7 = r6
            r6 = r4
        L64:
            com.android.systemui.display.data.repository.FocusedDisplayRepository r5 = r5.focusedDisplayRepository
            com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl r5 = (com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl) r5
            kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.focusedDisplayId
            kotlinx.coroutines.flow.StateFlow r5 = r5.$$delegate_0
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active r0 = new com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active
            r0.<init>()
            r0.deviceId = r6
            r0.displayId = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.setValue(r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository.show(java.lang.Integer, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
