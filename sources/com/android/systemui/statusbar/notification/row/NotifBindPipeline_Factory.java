package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationEntryProcessorFactoryLooperImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotifBindPipeline_Factory implements Provider {
    public static NotifBindPipeline newInstance(CommonNotifCollection commonNotifCollection, NotifBindPipelineLogger notifBindPipelineLogger, NotificationEntryProcessorFactoryLooperImpl notificationEntryProcessorFactoryLooperImpl) {
        NotifBindPipeline notifBindPipeline = new NotifBindPipeline();
        notifBindPipeline.mBindEntries = new ArrayMap();
        notifBindPipeline.mScratchCallbacksList = new ArrayList();
        NotifBindPipeline.AnonymousClass1 anonymousClass1 = new NotifBindPipeline.AnonymousClass1();
        anonymousClass1.this$0 = notifBindPipeline;
        VarHandle.storeStoreFence();
        notifBindPipeline.mCollectionListener = anonymousClass1;
        ((NotifPipeline) commonNotifCollection).addCollectionListener(anonymousClass1);
        notifBindPipeline.mLogger = notifBindPipelineLogger;
        NotifBindPipeline$$ExternalSyntheticLambda0 notifBindPipeline$$ExternalSyntheticLambda0 = new NotifBindPipeline$$ExternalSyntheticLambda0();
        notifBindPipeline$$ExternalSyntheticLambda0.f$0 = notifBindPipeline;
        VarHandle.storeStoreFence();
        NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor handlerProcessor = new NotificationEntryProcessorFactoryLooperImpl.HandlerProcessor(notificationEntryProcessorFactoryLooperImpl.mMainLooper);
        handlerProcessor.consumer = notifBindPipeline$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        notifBindPipeline.mStartProcessor = handlerProcessor;
        VarHandle.storeStoreFence();
        return notifBindPipeline;
    }
}
