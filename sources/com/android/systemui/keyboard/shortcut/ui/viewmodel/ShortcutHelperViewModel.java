package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import android.app.role.RoleManager;
import android.content.Context;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperCategoriesInteractor;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperCustomizationModeInteractor;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperStateInteractor;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperViewModel {
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context context;
    public final ShortcutHelperCustomizationModeInteractor customizationModeInteractor;
    public final int displayId;
    public final RoleManager roleManager;
    public final StateFlowImpl searchQuery;
    public final ReadonlyStateFlow shortcutsUiState;
    public final Flow shouldShow;
    public final ShortcutHelperStateInteractor stateInteractor;
    public final Context userContext;
    public final UserTracker userTracker;

    public ShortcutHelperViewModel(Context context, RoleManager roleManager, UserTracker userTracker, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ShortcutHelperStateInteractor shortcutHelperStateInteractor, ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor, ShortcutHelperCustomizationModeInteractor shortcutHelperCustomizationModeInteractor, int i) {
        this.context = context;
        this.roleManager = roleManager;
        this.userTracker = userTracker;
        this.backgroundDispatcher = coroutineDispatcher;
        this.stateInteractor = shortcutHelperStateInteractor;
        this.customizationModeInteractor = shortcutHelperCustomizationModeInteractor;
        this.displayId = i;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow("");
        this.searchQuery = stateFlowImplMutableStateFlow;
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        this.userContext = userTrackerImpl.createCurrentUserContext(userTrackerImpl.getUserContext());
        this.shouldShow = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.flowCombine(shortcutHelperCategoriesInteractor.shortcutCategories, shortcutHelperStateInteractor.state, new ShortcutHelperViewModel$shouldShow$1(this, null))), coroutineDispatcher);
        this.shortcutsUiState = FlowKt.stateIn(FlowKt.combine(stateFlowImplMutableStateFlow, shortcutHelperCategoriesInteractor.shortcutCategories, shortcutHelperCustomizationModeInteractor.isCustomizationModeEnabled, new ShortcutHelperViewModel$shortcutsUiState$1(this, null)), coroutineScope, SharingStarted.Companion.Lazily, ShortcutsUiState.Inactive.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[PHI: r5 r12 r13
  0x0050: PHI (r5v1 java.util.Iterator) = (r5v0 java.util.Iterator), (r5v2 java.util.Iterator) binds: [B:14:0x0047, B:28:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r12v2 java.util.List) = (r12v0 java.util.List), (r12v4 java.util.List) binds: [B:14:0x0047, B:28:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r13v4 int) = (r13v3 int), (r13v6 int) binds: [B:14:0x0047, B:28:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0086 -> B:23:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$excludeLauncherApp(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r11, java.util.List r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            r11.getClass()
            boolean r0 = r13 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1
            if (r0 == 0) goto L16
            r0 = r13
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$excludeLauncherApp$1
            r0.<init>(r11, r13)
        L1b:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 != r4) goto L3f
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$4
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            java.lang.Object r2 = r0.L$3
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8a
        L3f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L47:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.Iterator r13 = r12.iterator()
            r5 = r13
            r13 = r3
        L50:
            boolean r2 = r5.hasNext()
            r6 = 0
            if (r2 == 0) goto L9d
            java.lang.Object r2 = r5.next()
            r7 = r2
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r7 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r7
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r7 = r7.type
            boolean r8 = r7 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp
            if (r8 == 0) goto L99
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType$CurrentApp r7 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp) r7
            java.lang.String r7 = r7.packageName
            r0.L$0 = r12
            r0.L$1 = r6
            r0.L$2 = r5
            r0.L$3 = r2
            r0.L$4 = r6
            r0.I$0 = r13
            r0.I$1 = r3
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r8 = r11.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2 r9 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2
            r9.<init>(r11, r7, r6)
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r8, r9, r0)
            if (r6 != r1) goto L86
            return r1
        L86:
            r10 = r6
            r6 = r12
            r12 = r13
            r13 = r10
        L8a:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L97
            r13 = r12
            r12 = r6
            r6 = r2
            r2 = r4
            goto L9b
        L97:
            r13 = r12
            r12 = r6
        L99:
            r6 = r2
            r2 = r3
        L9b:
            if (r2 == 0) goto L50
        L9d:
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r6 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r6
            if (r6 == 0) goto La6
            java.util.List r11 = kotlin.collections.CollectionsKt.minus(r12, r6)
            return r11
        La6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel.access$excludeLauncherApp(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[PHI: r6 r12 r13
  0x0051: PHI (r6v1 java.util.Iterator) = (r6v0 java.util.Iterator), (r6v2 java.util.Iterator) binds: [B:14:0x0048, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r12v2 java.util.List) = (r12v0 java.util.List), (r12v4 java.util.List) binds: [B:14:0x0048, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r13v4 int) = (r13v3 int), (r13v6 int) binds: [B:14:0x0048, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0086 -> B:23:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getDefaultSelectedCategory(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r11, java.util.List r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            r11.getClass()
            boolean r0 = r13 instanceof com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1
            if (r0 == 0) goto L16
            r0 = r13
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1 r0 = (com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1 r0 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$getDefaultSelectedCategory$1
            r0.<init>(r11, r13)
        L1b:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 != r4) goto L40
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$4
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            java.lang.Object r2 = r0.L$3
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8a
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.Iterator r13 = r12.iterator()
            r6 = r13
            r13 = r3
        L51:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L9c
            java.lang.Object r2 = r6.next()
            r7 = r2
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r7 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r7
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r7 = r7.type
            boolean r8 = r7 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp
            if (r8 == 0) goto L98
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType$CurrentApp r7 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType.CurrentApp) r7
            java.lang.String r7 = r7.packageName
            r0.L$0 = r12
            r0.L$1 = r5
            r0.L$2 = r6
            r0.L$3 = r2
            r0.L$4 = r5
            r0.I$0 = r13
            r0.I$1 = r3
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r8 = r11.backgroundDispatcher
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2 r9 = new com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$isLauncherApp$2
            r9.<init>(r11, r7, r5)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r9, r0)
            if (r7 != r1) goto L86
            return r1
        L86:
            r10 = r7
            r7 = r12
            r12 = r13
            r13 = r10
        L8a:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L96
            r13 = r12
            r12 = r7
            r7 = r4
            goto L99
        L96:
            r13 = r12
            r12 = r7
        L98:
            r7 = r3
        L99:
            if (r7 == 0) goto L51
            goto L9d
        L9c:
            r2 = r5
        L9d:
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r2 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r2
            if (r2 == 0) goto La7
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r11 = r2.type
            if (r11 != 0) goto La6
            goto La7
        La6:
            return r11
        La7:
            java.lang.Object r11 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory r11 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory) r11
            if (r11 == 0) goto Lb2
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r11 = r11.type
            return r11
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel.access$getDefaultSelectedCategory(com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
