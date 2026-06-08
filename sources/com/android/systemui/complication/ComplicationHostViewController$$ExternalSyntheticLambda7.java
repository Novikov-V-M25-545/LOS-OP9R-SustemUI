package com.android.systemui.complication;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.widget.TextClock;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.complication.DreamClockTimeComplication;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComplicationHostViewController f$0;

    public /* synthetic */ ComplicationHostViewController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ComplicationHostViewController complicationHostViewController = this.f$0;
        switch (i) {
            case 0:
                ComplicationViewModel complicationViewModel = (ComplicationViewModel) obj;
                ComplicationId complicationId = complicationViewModel.mId;
                Complication complication = complicationViewModel.mComplication;
                DreamClockTimeComplication.DreamClockTimeViewHolder viewHolder = ((DaggerReferenceGlobalRootComponent.DreamClockTimeComplicationComponentImpl) ((DreamClockTimeComplication) complication).mComponentFactory.create()).getViewHolder();
                TextClock textClock = viewHolder.mView;
                if (textClock == null) {
                    Log.e("ComplicationHostVwCtrl", "invalid complication view. null view supplied by ViewHolder");
                } else {
                    if (!complicationHostViewController.mDreamOverlayStateController.containsState(4) && complicationHostViewController.mIsAnimationEnabled) {
                        textClock.setVisibility(4);
                    }
                    complicationHostViewController.mComplications.put(complicationId, viewHolder);
                    if (textClock.getParent() != null) {
                        Log.e("ComplicationHostVwCtrl", "View for complication " + complication.getClass() + " already has a parent. Make sure not to reuse complication views!");
                    }
                    ComplicationLayoutEngine complicationLayoutEngine = complicationHostViewController.mLayoutEngine;
                    ComplicationLayoutParams complicationLayoutParams = (ComplicationLayoutParams) viewHolder.mLayoutParamsProvider.get();
                    Log.d("ComplicationLayoutEng", "@" + Integer.toHexString(complicationLayoutEngine.hashCode()) + " addComplication: " + complicationId);
                    if (complicationLayoutEngine.mEntries.containsKey(complicationId)) {
                        complicationLayoutEngine.removeComplication(complicationId);
                    }
                    TouchInsetManager.TouchInsetSession touchInsetSession = complicationLayoutEngine.mSession;
                    int i2 = complicationLayoutParams.mPosition;
                    if (!complicationLayoutEngine.mPositions.containsKey(Integer.valueOf(i2))) {
                        HashMap map = complicationLayoutEngine.mPositions;
                        Integer numValueOf = Integer.valueOf(i2);
                        int iIntValue = ((Integer) complicationLayoutEngine.mDefaultDirectionalSpacingProvider.get()).intValue();
                        HashMap map2 = (HashMap) complicationLayoutEngine.mPositionDirectionMarginMapping.get(Integer.valueOf(complicationLayoutParams.mPosition));
                        ComplicationLayoutEngine.PositionGroup positionGroup = new ComplicationLayoutEngine.PositionGroup();
                        positionGroup.mDirectionGroups = new HashMap();
                        positionGroup.mDefaultDirectionalSpacing = iIntValue;
                        positionGroup.mDirectionalMargins = map2;
                        VarHandle.storeStoreFence();
                        map.put(numValueOf, positionGroup);
                    }
                    ComplicationLayoutEngine.PositionGroup positionGroup2 = (ComplicationLayoutEngine.PositionGroup) complicationLayoutEngine.mPositions.get(Integer.valueOf(i2));
                    positionGroup2.getClass();
                    int i3 = complicationLayoutParams.mDirection;
                    if (!positionGroup2.mDirectionGroups.containsKey(Integer.valueOf(i3))) {
                        HashMap map3 = positionGroup2.mDirectionGroups;
                        Integer numValueOf2 = Integer.valueOf(i3);
                        ComplicationLayoutEngine.DirectionGroup directionGroup = new ComplicationLayoutEngine.DirectionGroup();
                        directionGroup.mViews = new ArrayList();
                        directionGroup.mParent = positionGroup2;
                        VarHandle.storeStoreFence();
                        map3.put(numValueOf2, directionGroup);
                    }
                    ComplicationLayoutEngine.DirectionGroup directionGroup2 = (ComplicationLayoutEngine.DirectionGroup) positionGroup2.mDirectionGroups.get(Integer.valueOf(i3));
                    directionGroup2.getClass();
                    ComplicationLayoutEngine.ViewEntry viewEntry = new ComplicationLayoutEngine.ViewEntry();
                    viewEntry.mView = textClock;
                    textClock.setId(View.generateViewId());
                    viewEntry.mLayoutParams = complicationLayoutParams;
                    viewEntry.mTouchInsetSession = touchInsetSession;
                    viewEntry.mParent = directionGroup2;
                    Executor executor = touchInsetSession.mExecutor;
                    TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(2);
                    touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession;
                    touchInsetManager$$ExternalSyntheticLambda0.f$0 = textClock;
                    VarHandle.storeStoreFence();
                    executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
                    VarHandle.storeStoreFence();
                    directionGroup2.mViews.add(viewEntry);
                    directionGroup2.mViews.sort(Collections.reverseOrder());
                    directionGroup2.mParent.onEntriesChanged();
                    complicationLayoutEngine.mEntries.put(complicationId, viewEntry);
                    complicationLayoutEngine.mLayout.addView(textClock);
                }
                break;
            case 1:
                Rect rect = (Rect) obj;
                Map map4 = (Map) complicationHostViewController.mComplications.entrySet().stream().collect(Collectors.toMap(new ComplicationHostViewController$$ExternalSyntheticLambda1(0), new ComplicationHostViewController$$ExternalSyntheticLambda1(1)));
                ComplicationLayoutEngine complicationLayoutEngine2 = complicationHostViewController.mLayoutEngine;
                complicationLayoutEngine2.getClass();
                if (rect.width() != complicationLayoutEngine2.mScreenBounds.width() || rect.height() != complicationLayoutEngine2.mScreenBounds.height()) {
                    complicationLayoutEngine2.mScreenBounds = rect;
                    ComplicationLayoutEngine.updatePositionDirectionalMarginsMapping(complicationLayoutEngine2.mPositionDirectionMarginMapping, (ComplicationLayoutEngine.Margins) complicationLayoutEngine2.mComplicationMarginsProvider.get());
                    for (Map.Entry entry : map4.entrySet()) {
                        ComplicationLayoutEngine.ViewEntry viewEntry2 = (ComplicationLayoutEngine.ViewEntry) complicationLayoutEngine2.mEntries.get(entry.getKey());
                        if (viewEntry2 != null) {
                            viewEntry2.mLayoutParams = (ComplicationLayoutParams) entry.getValue();
                        }
                    }
                    for (Integer num : complicationLayoutEngine2.mPositions.keySet()) {
                        ComplicationLayoutEngine.PositionGroup positionGroup3 = (ComplicationLayoutEngine.PositionGroup) complicationLayoutEngine2.mPositions.get(num);
                        Map map5 = (Map) complicationLayoutEngine2.mPositionDirectionMarginMapping.get(num);
                        positionGroup3.getClass();
                        if (map5.keySet().containsAll(positionGroup3.mDirectionalMargins.keySet())) {
                            HashMap map6 = positionGroup3.mDirectionalMargins;
                            ComplicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0 complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0();
                            complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0.f$0 = map5;
                            VarHandle.storeStoreFence();
                            map6.replaceAll(complicationLayoutEngine$PositionGroup$$ExternalSyntheticLambda0);
                        } else {
                            Log.e("ComplicationLayoutEng", "Directional margins map does not have the same keys");
                        }
                        positionGroup3.mDefaultDirectionalSpacing = ((Integer) complicationLayoutEngine2.mDefaultDirectionalSpacingProvider.get()).intValue();
                        Iterator it = positionGroup3.mDirectionGroups.values().iterator();
                        while (it.hasNext()) {
                            ((ComplicationLayoutEngine.DirectionGroup) it.next()).mViews.sort(Collections.reverseOrder());
                        }
                        positionGroup3.onEntriesChanged();
                    }
                    Log.d("ComplicationLayoutEng", "Updated position for complications as screen size changed to width = " + rect.width() + "px, height = " + rect.height() + "px.");
                }
                break;
            case 2:
                ComplicationId complicationId2 = (ComplicationId) obj;
                complicationHostViewController.mLayoutEngine.removeComplication(complicationId2);
                complicationHostViewController.mComplications.remove(complicationId2);
                break;
            default:
                ComplicationId complicationId3 = (ComplicationId) obj;
                complicationHostViewController.mLayoutEngine.removeComplication(complicationId3);
                complicationHostViewController.mComplications.remove(complicationId3);
                break;
        }
    }
}
