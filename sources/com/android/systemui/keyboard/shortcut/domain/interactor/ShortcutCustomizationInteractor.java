package com.android.systemui.keyboard.shortcut.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperCustomizationModeRepository;
import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutCustomizationState;
import com.android.systemui.keyboard.shortcut.shared.model.AppShortcutInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationInteractor {
    public CustomShortcutCategoriesRepository customShortcutRepository;
    public ShortcutHelperCustomizationModeRepository customizationModeRepository;
    public ReadonlyStateFlow pressedKeys;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1, reason: invalid class name */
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
            return ShortcutCustomizationInteractor.this.confirmAndSetShortcutCurrentlyBeingCustomized(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06761(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ShortcutCustomizationInteractor.this.deleteShortcutCurrentlyBeingCustomized(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object confirmAndSetShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$confirmAndSetShortcutCurrentlyBeingCustomized$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r5 = r4.customShortcutRepository
            r0.label = r3
            java.lang.Object r5 = r5.confirmAndSetShortcutCurrentlyBeingCustomized(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            r0 = r5
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r0 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r0
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r1 = com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult.SUCCESS
            if (r0 != r1) goto L47
            r4.updateAppShortcutsModifiedInCurrentCustomizationSession()
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.confirmAndSetShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.C06761
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1 r0 = (com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.C06761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1 r0 = new com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor$deleteShortcutCurrentlyBeingCustomized$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository r5 = r4.customShortcutRepository
            r0.label = r3
            java.lang.Object r5 = r5.deleteShortcutCurrentlyBeingCustomized(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            r0 = r5
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r0 = (com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult) r0
            com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult r1 = com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult.SUCCESS
            if (r0 != r1) goto L47
            r4.updateAppShortcutsModifiedInCurrentCustomizationSession()
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutCustomizationInteractor.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void updateAppShortcutsModifiedInCurrentCustomizationSession() {
        AppShortcutCustomizationState appShortcutCustomizationState;
        ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) ((ShortcutCustomizationRequestInfo) this.customShortcutRepository._shortcutBeingCustomized.getValue());
        if (Intrinsics.areEqual(singleShortcutCustomization.getCategoryType(), ShortcutCategoryType.AppCategories.INSTANCE)) {
            ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository = this.customizationModeRepository;
            String label = singleShortcutCustomization.getLabel();
            String packageName = singleShortcutCustomization.getPackageName();
            String className = singleShortcutCustomization.getClassName();
            AppShortcutInfo appShortcutInfo = new AppShortcutInfo();
            appShortcutInfo.label = label;
            appShortcutInfo.packageName = packageName;
            appShortcutInfo.className = className;
            VarHandle.storeStoreFence();
            if (singleShortcutCustomization instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
                appShortcutCustomizationState = AppShortcutCustomizationState.NOT_CUSTOMIZED;
            } else {
                if (!(singleShortcutCustomization instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete)) {
                    throw new NoWhenBranchMatchedException();
                }
                appShortcutCustomizationState = AppShortcutCustomizationState.CUSTOMIZED;
            }
            if (!((Boolean) shortcutHelperCustomizationModeRepository.isCustomizationModeEnabled.$$delegate_0.getValue()).booleanValue() || shortcutHelperCustomizationModeRepository.appShortcutsPreCustomizationStates.containsKey(appShortcutInfo)) {
                return;
            }
            shortcutHelperCustomizationModeRepository.appShortcutsPreCustomizationStates.put(appShortcutInfo, appShortcutCustomizationState);
        }
    }
}
