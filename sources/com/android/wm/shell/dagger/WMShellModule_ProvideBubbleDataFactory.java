package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.view.LayoutInflater;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleData$$ExternalSyntheticLambda3;
import com.android.wm.shell.bubbles.BubbleEducationController;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideBubbleDataFactory implements Provider {
    public static BubbleData provideBubbleData(Context context, BubbleLogger bubbleLogger, BubblePositioner bubblePositioner, BubbleEducationController bubbleEducationController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        BubbleData bubbleData = new BubbleData();
        bubbleData.mSuppressedBubbles = new ArrayMap();
        bubbleData.mVisibleLocusIds = new ArraySet();
        bubbleData.mTimeSource = new BubbleData$$ExternalSyntheticLambda3();
        bubbleData.mSuppressedGroupKeys = new HashMap();
        bubbleData.mLogger = bubbleLogger;
        bubbleData.mPositioner = bubblePositioner;
        bubbleData.mEducationController = bubbleEducationController;
        bubbleData.mMainExecutor = shellExecutor;
        bubbleData.mBgExecutor = shellExecutor2;
        BubbleOverflow bubbleOverflow = new BubbleOverflow();
        bubbleOverflow.context = context;
        bubbleOverflow.positioner = bubblePositioner;
        bubbleOverflow.inflater = LayoutInflater.from(context);
        bubbleOverflow.updateResources();
        bubbleOverflow.expandedView = null;
        bubbleOverflow.overflowBtn = null;
        VarHandle.storeStoreFence();
        bubbleData.mOverflow = bubbleOverflow;
        ArrayList arrayList = new ArrayList();
        bubbleData.mBubbles = arrayList;
        ArrayList arrayList2 = new ArrayList();
        bubbleData.mOverflowBubbles = arrayList2;
        bubbleData.mPendingBubbles = new HashMap();
        bubbleData.mStateChange = new BubbleData.Update(arrayList, arrayList2);
        bubbleData.mMaxBubbles = bubblePositioner.mMaxBubbles;
        bubbleData.mMaxOverflowBubbles = context.getResources().getInteger(R.integer.bubbles_max_overflow);
        VarHandle.storeStoreFence();
        return bubbleData;
    }
}
