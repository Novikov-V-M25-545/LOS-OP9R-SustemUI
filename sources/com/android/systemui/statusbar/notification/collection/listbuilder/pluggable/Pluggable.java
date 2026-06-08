package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import android.os.Trace;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pluggable {
    public ShadeListBuilder$$ExternalSyntheticLambda0 mListener;
    public final String mName;

    public Pluggable(String str) {
        this.mName = str;
    }

    public final void invalidateList(String str) {
        if (this.mListener != null) {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "Pluggable<" + this.mName + ">.invalidateList");
            }
            ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = this.mListener;
            int i = shadeListBuilder$$ExternalSyntheticLambda0.$r8$classId;
            ShadeListBuilder shadeListBuilder = shadeListBuilder$$ExternalSyntheticLambda0.f$0;
            switch (i) {
                case 1:
                    shadeListBuilder.getClass();
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("NotifPromoter", (NotifPromoter) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(5);
                    break;
                case 2:
                    shadeListBuilder.getClass();
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("ReorderingNowAllowed", (NotifStabilityManager) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(4);
                    break;
                case 3:
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("NotifSection", (NotifSectioner) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(7);
                    break;
                case 4:
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("NotifComparator", (NotifComparator) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(7);
                    break;
                case 5:
                    shadeListBuilder.getClass();
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("Pre-render Invalidator", (Invalidator) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(9);
                    break;
                case 6:
                    shadeListBuilder.getClass();
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("Pre-group NotifFilter", (NotifFilter) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(3);
                    break;
                default:
                    shadeListBuilder.getClass();
                    Assert.isMainThread();
                    shadeListBuilder.mLogger.logPluggableInvalidated("Finalize NotifFilter", (NotifFilter) this, shadeListBuilder.mPipelineState.mState, str);
                    shadeListBuilder.rebuildListIfBefore(8);
                    break;
            }
            Trace.endSection();
        }
    }

    public void onCleanup() {
    }
}
