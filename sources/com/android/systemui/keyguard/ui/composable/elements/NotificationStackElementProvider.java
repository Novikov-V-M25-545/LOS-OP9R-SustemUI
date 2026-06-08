package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationStackElementProvider implements LockscreenElementProvider {
    public final Context context;
    public final Lazy elements$delegate;
    public final dagger.Lazy stackScrollView;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 viewModelFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotificationElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ NotificationStackElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(684867818);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationElement.LockscreenElement (NotificationStackElementProvider.kt:64)");
                }
                this.this$0.NotificationStack((ContentScope) lockscreenScope.getContentScope(), null, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                NotificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0 notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0 = new NotificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0();
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(notificationStackElementProvider$NotificationElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final ElementKey getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }
    }

    public NotificationStackElementProvider(Context context, dagger.Lazy lazy, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass86 anonymousClass86, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, NotificationStackScrollLayout notificationStackScrollLayout, SharedNotificationContainerBinder sharedNotificationContainerBinder) {
        this.context = context;
        this.stackScrollView = lazy;
        this.viewModelFactory = anonymousClass86;
        NotificationStackElementProvider$$ExternalSyntheticLambda0 notificationStackElementProvider$$ExternalSyntheticLambda0 = new NotificationStackElementProvider$$ExternalSyntheticLambda0(0);
        notificationStackElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(notificationStackElementProvider$$ExternalSyntheticLambda0);
        if (!Intrinsics.areEqual(notificationStackScrollLayout.getParent(), sharedNotificationContainer)) {
            ViewParent parent = notificationStackScrollLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(notificationStackScrollLayout);
            }
            sharedNotificationContainer.addView(notificationStackScrollLayout);
        }
        sharedNotificationContainerBinder.bind(sharedNotificationContainer, sharedNotificationContainerViewModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void NotificationStack(com.android.compose.animation.scene.ContentScope r9, androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r8 = this;
            r0 = 1007556828(0x3c0e18dc, float:0.008672919)
            androidx.compose.runtime.Composer r4 = r11.startRestartGroup(r0)
            boolean r11 = r4.changed(r9)
            if (r11 == 0) goto Lf
            r11 = 4
            goto L10
        Lf:
            r11 = 2
        L10:
            r11 = r11 | r12
            r11 = r11 | 48
            boolean r12 = r4.changedInstance(r8)
            if (r12 == 0) goto L1c
            r12 = 256(0x100, float:3.59E-43)
            goto L1e
        L1c:
            r12 = 128(0x80, float:1.8E-43)
        L1e:
            r11 = r11 | r12
            r12 = r11 & 147(0x93, float:2.06E-43)
            r0 = 146(0x92, float:2.05E-43)
            r7 = 1
            if (r12 == r0) goto L28
            r12 = r7
            goto L29
        L28:
            r12 = 0
        L29:
            r0 = r11 & 1
            boolean r12 = r4.shouldExecute(r12, r0)
            if (r12 == 0) goto L8e
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L3e
            java.lang.String r12 = "com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationStack (NotificationStackElementProvider.kt:88)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12)
        L3e:
            dagger.Lazy r12 = r8.stackScrollView
            java.lang.Object r12 = r12.get()
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r12 = (com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout) r12
            boolean r0 = r4.changedInstance(r8)
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L58
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L65
        L58:
            com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda0 r1 = new com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda0
            r1.<init>(r7)
            r1.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        L65:
            r3 = r1
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 6
            r6 = 6
            java.lang.String r1 = "Notifications"
            r2 = 0
            java.lang.Object r0 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6)
            r3 = r0
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r3 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel) r3
            r0 = 0
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r10, r0, r7, r1)
            r6 = r11 & 14
            r1 = r9
            r2 = r12
            r5 = r4
            r4 = r0
            com.android.systemui.notifications.ui.composable.NotificationsKt.ConstrainedNotificationStack(r1, r2, r3, r4, r5, r6)
            r4 = r5
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L92
        L8e:
            r1 = r9
            r4.skipToGroupEnd()
        L92:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto La9
            com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda2 r11 = new com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider$$ExternalSyntheticLambda2
            r11.<init>()
            r11.f$0 = r8
            r11.f$1 = r1
            r11.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r11)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.NotificationStackElementProvider.NotificationStack(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
