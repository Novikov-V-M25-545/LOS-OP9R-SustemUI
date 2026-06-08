package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.content.Context;
import android.os.Trace;
import android.widget.ImageView;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.domain.interactor.DisplayWindowPropertiesInteractorImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.icon.IconBuilder;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore implements NotificationIconContainerViewBinder.IconViewStore, Activatable {
    public final ConcurrentHashMap cachedIcons = new ConcurrentHashMap();
    public final int displayId;
    public final DisplayWindowPropertiesInteractorImpl displayWindowPropertiesInteractor;
    public final IconManager iconManager;
    public final ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 iconUpdateRequiredListener;
    public final NotifCollection notifCollection;
    public final ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 notifCollectionListener;
    public final NotifPipeline notifPipeline;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        ConnectedDisplaysStatusBarNotificationIconViewStore create(int i);
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1, reason: invalid class name */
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
            ConnectedDisplaysStatusBarNotificationIconViewStore.this.activate(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ConnectedDisplaysStatusBarNotificationIconViewStore.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
                ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore = ConnectedDisplaysStatusBarNotificationIconViewStore.this;
                connectedDisplaysStatusBarNotificationIconViewStore.notifPipeline.addCollectionListener(connectedDisplaysStatusBarNotificationIconViewStore.notifCollectionListener);
                IconManager iconManager = connectedDisplaysStatusBarNotificationIconViewStore.iconManager;
                ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 = connectedDisplaysStatusBarNotificationIconViewStore.iconUpdateRequiredListener;
                iconManager.getClass();
                if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                    throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
                }
                iconManager.onIconUpdateRequiredListeners.add(connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1);
                this.label = 1;
                DelayKt.awaitCancellation(this);
                return coroutineSingletons;
            } catch (Throwable th) {
                ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore2 = ConnectedDisplaysStatusBarNotificationIconViewStore.this;
                NotifPipeline notifPipeline = connectedDisplaysStatusBarNotificationIconViewStore2.notifPipeline;
                ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 = connectedDisplaysStatusBarNotificationIconViewStore2.notifCollectionListener;
                NotifCollection notifCollection = notifPipeline.mNotifCollection;
                notifCollection.getClass();
                Assert.isMainThread();
                notifCollection.mNotifCollectionListeners.remove(connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1);
                IconManager iconManager2 = connectedDisplaysStatusBarNotificationIconViewStore2.iconManager;
                ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$12 = connectedDisplaysStatusBarNotificationIconViewStore2.iconUpdateRequiredListener;
                iconManager2.getClass();
                if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                    throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
                }
                iconManager2.onIconUpdateRequiredListeners.remove(connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$12);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$iconView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07911 implements Function {
        public /* synthetic */ DisplayWindowProperties $displayWindowProperties;
        public /* synthetic */ NotificationEntry $entry;
        public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            Context context = this.$displayWindowProperties.context;
            IconManager iconManager = this.this$0.iconManager;
            NotificationEntry notificationEntry = this.$entry;
            iconManager.getClass();
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "IconManager.createSbIconView");
            }
            try {
                if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
                    throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
                }
                StatusBarIconView statusBarIconViewCreateIconView = IconBuilder.createIconView(notificationEntry, context);
                statusBarIconViewCreateIconView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                iconManager.setIcon(notificationEntry, (StatusBarIcon) iconManager.getIconDescriptors(notificationEntry).component1(), statusBarIconViewCreateIconView);
                return statusBarIconViewCreateIconView;
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }

    public ConnectedDisplaysStatusBarNotificationIconViewStore(int i, NotifCollection notifCollection, IconManager iconManager, DisplayWindowPropertiesInteractorImpl displayWindowPropertiesInteractorImpl, NotifPipeline notifPipeline) {
        this.displayId = i;
        this.notifCollection = notifCollection;
        this.iconManager = iconManager;
        this.displayWindowPropertiesInteractor = displayWindowPropertiesInteractorImpl;
        this.notifPipeline = notifPipeline;
        ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 = new ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1();
        connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconUpdateRequiredListener = connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1;
        ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 = new ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1();
        connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifCollectionListener = connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void activate(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1 r0 = (com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1 r0 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1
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
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2 r5 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.activate(kotlin.coroutines.Continuation):void");
    }

    @Override // com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore
    public final StatusBarIconView iconView(String str) {
        NotificationEntry entry = this.notifCollection.getEntry(str);
        if (entry == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("No notification entry found for key: ", str, "ConnectedDisplaysNotifIconViewStore");
            return null;
        }
        DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl = this.displayWindowPropertiesInteractor.repo;
        int i = this.displayId;
        DisplayWindowProperties displayWindowProperties = displayWindowPropertiesRepositoryImpl.get(i, 2000);
        if (displayWindowProperties == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No display properties found for display id: ", "ConnectedDisplaysNotifIconViewStore");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.cachedIcons;
        C07911 c07911 = new C07911();
        c07911.$displayWindowProperties = displayWindowProperties;
        c07911.this$0 = this;
        c07911.$entry = entry;
        VarHandle.storeStoreFence();
        return (StatusBarIconView) concurrentHashMap.computeIfAbsent(str, c07911);
    }
}
