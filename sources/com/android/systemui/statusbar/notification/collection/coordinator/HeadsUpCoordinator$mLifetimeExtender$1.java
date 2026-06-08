package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mLifetimeExtender$1 implements NotifLifetimeExtender {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension$1(NotificationEntry notificationEntry) {
        Runnable runnable = (Runnable) this.this$0.mNotifsExtendingLifetime.remove(notificationEntry);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final String getName() {
        return "HeadsUpCoordinator";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        HeadsUpManager headsUpManager = headsUpCoordinator.mHeadsUpManager;
        String str = notificationEntry.key;
        int i2 = 0;
        if (((HeadsUpManagerImpl) headsUpManager).canRemoveImmediately(str)) {
            return false;
        }
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = ((HeadsUpManagerImpl) headsUpManager).getHeadsUpEntry(str);
        int i3 = 1;
        if (headsUpEntry != null ? headsUpEntry.isSticky() : false) {
            long earliestRemovalTime = ((HeadsUpManagerImpl) headsUpManager).getEarliestRemovalTime(str);
            ArrayMap arrayMap = headsUpCoordinator.mNotifsExtendingLifetime;
            HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 = new HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1(i2);
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.this$0 = headsUpCoordinator;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.$entry = notificationEntry;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.$reason = i;
            VarHandle.storeStoreFence();
            arrayMap.put(notificationEntry, delayableExecutor.executeDelayed(headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1, earliestRemovalTime));
        } else {
            HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12 = new HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1(i3);
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.this$0 = headsUpCoordinator;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.$entry = notificationEntry;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.$reason = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12);
            headsUpCoordinator.mNotifsExtendingLifetime.put(notificationEntry, null);
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void setCallback(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12) {
        this.this$0.mEndLifetimeExtension = notifCollection$$ExternalSyntheticLambda12;
    }
}
