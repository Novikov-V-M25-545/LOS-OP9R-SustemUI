package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Invalidator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifPipeline implements CommonNotifCollection {
    public final NotifCollection mNotifCollection;
    public final RenderStageManager mRenderStageManager;
    public final ShadeListBuilder mShadeListBuilder;

    public NotifPipeline(NotifCollection notifCollection, ShadeListBuilder shadeListBuilder, RenderStageManager renderStageManager) {
        this.mNotifCollection = notifCollection;
        this.mShadeListBuilder = shadeListBuilder;
        this.mRenderStageManager = renderStageManager;
    }

    public final void addCollectionListener(NotifCollectionListener notifCollectionListener) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.mNotifCollectionListeners.addIfAbsent(notifCollectionListener);
    }

    public final void addFinalizeFilter(NotifFilter notifFilter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mNotifFinalizeFilters.add(notifFilter);
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(7);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifFilter.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
    }

    public final void addNotificationLifetimeExtender(NotifLifetimeExtender notifLifetimeExtender) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.checkForReentrantCall();
        if (notifCollection.mLifetimeExtenders.contains(notifLifetimeExtender)) {
            throw new IllegalArgumentException("Extender " + notifLifetimeExtender + " already added.");
        }
        notifCollection.mLifetimeExtenders.add(notifLifetimeExtender);
        NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = new NotifCollection$$ExternalSyntheticLambda12();
        notifCollection$$ExternalSyntheticLambda12.f$0 = notifCollection;
        VarHandle.storeStoreFence();
        notifLifetimeExtender.setCallback(notifCollection$$ExternalSyntheticLambda12);
    }

    public final void addOnBeforeFinalizeFilterListener(OnBeforeFinalizeFilterListener onBeforeFinalizeFilterListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeFinalizeFilterListeners.addIfAbsent(onBeforeFinalizeFilterListener);
    }

    public final void addOnBeforeRenderListListener(OnBeforeRenderListListener onBeforeRenderListListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeRenderListListeners.addIfAbsent(onBeforeRenderListListener);
    }

    public final void addOnBeforeTransformGroupsListener(OnBeforeTransformGroupsListener onBeforeTransformGroupsListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeTransformGroupsListeners.addIfAbsent(onBeforeTransformGroupsListener);
    }

    public final void addPreGroupFilter(NotifFilter notifFilter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mNotifPreGroupFilters.add(notifFilter);
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(6);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifFilter.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
    }

    public final void addPreRenderInvalidator(Invalidator invalidator) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(5);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        invalidator.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
    }

    public final void addPromoter(NotifPromoter notifPromoter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mNotifPromoters.add(notifPromoter);
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(1);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifPromoter.mListener = shadeListBuilder$$ExternalSyntheticLambda0;
    }

    public final Collection getAllNotifs() {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        return notifCollection.mReadOnlyNotificationSet;
    }
}
