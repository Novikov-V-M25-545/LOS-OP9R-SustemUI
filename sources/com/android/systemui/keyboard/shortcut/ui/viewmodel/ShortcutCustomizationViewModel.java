package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import android.content.Context;
import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.util.Arrays;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationViewModel extends ExclusiveActivatable {
    public static final List SUPPORTED_MODIFIERS;
    public StateFlowImpl _shortcutCustomizationUiState;
    public Context context;
    public KeyEvent keyDownEventCache;
    public ShortcutCustomizationInteractor shortcutCustomizationInteractor;
    public ReadonlyStateFlow shortcutCustomizationUiState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShortcutCustomizationRequestResult.values().length];
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult2 = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ShortcutCustomizationRequestResult shortcutCustomizationRequestResult3 = ShortcutCustomizationRequestResult.SUCCESS;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1, reason: invalid class name */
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
            return ShortcutCustomizationViewModel.this.deleteShortcutCurrentlyBeingCustomized(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06771(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ShortcutCustomizationViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ShortcutCustomizationViewModel this$0;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.util.List r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 229
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass2.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06781(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShortcutCustomizationViewModel.this.onSetShortcut(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06791(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShortcutCustomizationViewModel.this.resetAllCustomShortcuts(this);
        }
    }

    static {
        int i = Key.$r8$clinit;
        SUPPORTED_MODIFIERS = Arrays.asList(Key.m521boximpl(Key.MetaLeft), Key.m521boximpl(Key.MetaRight), Key.m521boximpl(Key.CtrlRight), Key.m521boximpl(Key.CtrlLeft), Key.m521boximpl(Key.AltLeft), Key.m521boximpl(Key.AltRight), Key.m521boximpl(Key.ShiftLeft), Key.m521boximpl(Key.ShiftRight), Key.m521boximpl(Key.Function), Key.m521boximpl(Key.Symbol));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getErrorMessageForPressedKeys(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel r4, java.util.List r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$getErrorMessageForPressedKeys$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            boolean r5 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r5 = r5.isEmpty()
            r6 = 0
            r0.L$0 = r6
            r0.Z$0 = r5
            r0.label = r3
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r4.shortcutCustomizationInteractor
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r6 = r6.customShortcutRepository
            java.lang.Object r6 = r6.isSelectedKeyCombinationAvailable(r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5 = r5 | r6
            if (r5 == 0) goto L5d
            java.lang.String r4 = ""
            return r4
        L5d:
            android.content.Context r4 = r4.context
            r5 = 2131954492(0x7f130b3c, float:1.9545485E38)
            java.lang.String r4 = r4.getString(r5)
            r4.getClass()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.access$getErrorMessageForPressedKeys(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$deleteShortcutCurrentlyBeingCustomized$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            r0.label = r3
            java.lang.Object r6 = r6.deleteShortcutCurrentlyBeingCustomized(r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r6 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r6
            kotlinx.coroutines.flow.StateFlowImpl r5 = r5._shortcutCustomizationUiState
        L41:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r1 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r1
            int[] r2 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r6.ordinal()
            r2 = r2[r4]
            if (r2 != r3) goto L54
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r1 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L54:
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L41
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06771
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4d
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r5 = r4.shortcutCustomizationInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r5 = r5.pressedKeys
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2 r2 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onActivated$2
            r2.<init>()
            r2.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r3
            kotlinx.coroutines.flow.StateFlow r4 = r5.$$delegate_0
            java.lang.Object r4 = r4.collect(r2, r0)
            if (r4 != r1) goto L4d
            return r1
        L4d:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onSetShortcut(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06781
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$onSetShortcut$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3d
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r9 = r8.shortcutCustomizationInteractor
            r0.label = r3
            java.lang.Object r9 = r9.confirmAndSetShortcutCurrentlyBeingCustomized(r0)
            if (r9 != r1) goto L3d
            return r1
        L3d:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r9 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r9
            kotlinx.coroutines.flow.StateFlowImpl r0 = r8._shortcutCustomizationUiState
        L41:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r2 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r2
            int r4 = r9.ordinal()
            if (r4 == 0) goto L8e
            r5 = 29
            r6 = 0
            if (r4 == r3) goto L75
            r7 = 2
            if (r4 != r7) goto L6f
            android.content.Context r4 = r8.context
            r7 = 2131954491(0x7f130b3b, float:1.9545483E38)
            java.lang.String r4 = r4.getString(r7)
            boolean r7 = r2 instanceof com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog
            if (r7 == 0) goto L67
            r7 = r2
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r7 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog) r7
            goto L68
        L67:
            r7 = r6
        L68:
            if (r7 == 0) goto L90
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r2 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog.copy$default(r7, r4, r6, r6, r5)
            goto L90
        L6f:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L75:
            android.content.Context r4 = r8.context
            r7 = 2131954492(0x7f130b3c, float:1.9545485E38)
            java.lang.String r4 = r4.getString(r7)
            boolean r7 = r2 instanceof com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog
            if (r7 == 0) goto L86
            r7 = r2
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r7 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog) r7
            goto L87
        L86:
            r7 = r6
        L87:
            if (r7 == 0) goto L90
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$AddShortcutDialog r2 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.AddShortcutDialog.copy$default(r7, r4, r6, r6, r5)
            goto L90
        L8e:
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r2 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L90:
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L41
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.onSetShortcut(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resetAllCustomShortcuts(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06791
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.C06791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel$resetAllCustomShortcuts$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor r6 = r5.shortcutCustomizationInteractor
            r0.label = r3
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r6 = r6.customShortcutRepository
            java.lang.Object r6 = r6.resetAllCustomShortcuts(r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r6 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r6
            kotlinx.coroutines.flow.StateFlowImpl r5 = r5._shortcutCustomizationUiState
        L43:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r1 = (com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState) r1
            int[] r2 = com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.WhenMappings.$EnumSwitchMapping$0
            int r4 = r6.ordinal()
            r2 = r2[r4]
            if (r2 != r3) goto L56
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState$Inactive r1 = com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState.Inactive.INSTANCE
        L56:
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L43
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel.resetAllCustomShortcuts(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
