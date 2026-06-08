package com.android.systemui.qs.ui.composable;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.notifications.ui.composable.NotificationsShadeSessionModule$provideShadeSession$1;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.Scene;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsScene extends ExclusiveActivatable implements Scene {
    public final Lazy actionsViewModel$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass103 actionsViewModelFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass104 contentViewModelFactory;
    public final InteractionJankMonitor jankMonitor;
    public final SceneKey key = Scenes.QuickSettings;
    public final dagger.Lazy notificationStackScrollView;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 notificationsPlaceholderViewModelFactory;
    public final NotificationsShadeSessionModule$provideShadeSession$1 shadeSession;
    public final ReadonlyStateFlow userActions;

    /* JADX INFO: renamed from: com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1, reason: invalid class name */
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
            QuickSettingsScene.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public QuickSettingsScene(NotificationsShadeSessionModule$provideShadeSession$1 notificationsShadeSessionModule$provideShadeSession$1, dagger.Lazy lazy, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 anonymousClass86, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass103 anonymousClass103, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass104 anonymousClass104, InteractionJankMonitor interactionJankMonitor) {
        this.shadeSession = notificationsShadeSessionModule$provideShadeSession$1;
        this.notificationStackScrollView = lazy;
        this.notificationsPlaceholderViewModelFactory = anonymousClass86;
        this.actionsViewModelFactory = anonymousClass103;
        this.contentViewModelFactory = anonymousClass104;
        this.jankMonitor = interactionJankMonitor;
        QuickSettingsScene$$ExternalSyntheticLambda0 quickSettingsScene$$ExternalSyntheticLambda0 = new QuickSettingsScene$$ExternalSyntheticLambda0();
        quickSettingsScene$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(quickSettingsScene$$ExternalSyntheticLambda0);
        this.actionsViewModel$delegate = lazy2;
        this.userActions = ((QuickSettingsUserActionsViewModel) lazy2.getValue()).actions;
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
            boolean r0 = r5 instanceof com.android.systemui.qs.ui.composable.QuickSettingsScene.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1 r0 = (com.android.systemui.qs.ui.composable.QuickSettingsScene.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1 r0 = new com.android.systemui.qs.ui.composable.QuickSettingsScene$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Lazy r4 = r4.actionsViewModel$delegate
            java.lang.Object r4 = r4.getValue()
            com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel r4 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsUserActionsViewModel) r4
            r0.label = r3
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsScene.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
