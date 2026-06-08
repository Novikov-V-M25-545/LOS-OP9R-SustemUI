package com.android.systemui.complication;

import android.os.Debug;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationHostViewController extends ViewController {
    public static final boolean DEBUG = Log.isLoggable("ComplicationHostVwCtrl", 3);
    public ComplicationCollectionViewModel mComplicationCollectionViewModel;
    public AnonymousClass1 mComplicationViewModelObserver;
    public HashMap mComplications;
    public ConfigurationInteractor mConfigurationInteractor;
    public DreamOverlayStateController mDreamOverlayStateController;
    public ArrayList mFlows;
    boolean mIsAnimationEnabled;
    public ComplicationLayoutEngine mLayoutEngine;
    public LifecycleOwner mLifecycleOwner;
    public CoroutineDispatcher mMainDispatcher;

    /* JADX INFO: renamed from: com.android.systemui.complication.ComplicationHostViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Observer {
        public /* synthetic */ ComplicationHostViewController this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Collection collection = (Collection) obj;
            ComplicationHostViewController complicationHostViewController = this.this$0;
            complicationHostViewController.getClass();
            if (ComplicationHostViewController.DEBUG) {
                Log.d("ComplicationHostVwCtrl", "updateComplications called. Callers = " + Debug.getCallers(25));
                Log.d("ComplicationHostVwCtrl", "    mComplications = " + complicationHostViewController.mComplications.toString());
                Log.d("ComplicationHostVwCtrl", "    complications = " + collection.toString());
            }
            int i = 2;
            Collection collection2 = (Collection) collection.stream().map(new ComplicationHostViewController$$ExternalSyntheticLambda1(i)).collect(Collectors.toSet());
            Stream stream = complicationHostViewController.mComplications.keySet().stream();
            ComplicationHostViewController$$ExternalSyntheticLambda4 complicationHostViewController$$ExternalSyntheticLambda4 = new ComplicationHostViewController$$ExternalSyntheticLambda4(0);
            complicationHostViewController$$ExternalSyntheticLambda4.f$0 = collection2;
            VarHandle.storeStoreFence();
            Collection collection3 = (Collection) stream.filter(complicationHostViewController$$ExternalSyntheticLambda4).collect(Collectors.toSet());
            ComplicationHostViewController$$ExternalSyntheticLambda7 complicationHostViewController$$ExternalSyntheticLambda7 = new ComplicationHostViewController$$ExternalSyntheticLambda7(i);
            complicationHostViewController$$ExternalSyntheticLambda7.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            collection3.forEach(complicationHostViewController$$ExternalSyntheticLambda7);
            Stream stream2 = collection.stream();
            ComplicationHostViewController$$ExternalSyntheticLambda4 complicationHostViewController$$ExternalSyntheticLambda42 = new ComplicationHostViewController$$ExternalSyntheticLambda4(1);
            complicationHostViewController$$ExternalSyntheticLambda42.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            Collection collection4 = (Collection) stream2.filter(complicationHostViewController$$ExternalSyntheticLambda42).collect(Collectors.toSet());
            ComplicationHostViewController$$ExternalSyntheticLambda7 complicationHostViewController$$ExternalSyntheticLambda72 = new ComplicationHostViewController$$ExternalSyntheticLambda7(0);
            complicationHostViewController$$ExternalSyntheticLambda72.f$0 = complicationHostViewController;
            VarHandle.storeStoreFence();
            collection4.forEach(complicationHostViewController$$ExternalSyntheticLambda72);
        }
    }

    public int getComplicationCount() {
        return this.mComplications.size();
    }

    public final List getViewsAtPosition(int i) {
        Stream stream = this.mLayoutEngine.mPositions.entrySet().stream();
        ComplicationLayoutEngine$$ExternalSyntheticLambda0 complicationLayoutEngine$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$$ExternalSyntheticLambda0();
        complicationLayoutEngine$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(complicationLayoutEngine$$ExternalSyntheticLambda0);
        final int i2 = 0;
        Stream streamFlatMap = streamFilter.flatMap(new Function() { // from class: com.android.systemui.complication.ComplicationLayoutEngine$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i2) {
                    case 0:
                        ComplicationLayoutEngine.PositionGroup positionGroup = (ComplicationLayoutEngine.PositionGroup) ((Map.Entry) obj).getValue();
                        positionGroup.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = positionGroup.mDirectionGroups.values().iterator();
                        while (it.hasNext()) {
                            arrayList.addAll(((ComplicationLayoutEngine.DirectionGroup) it.next()).mViews);
                        }
                        return arrayList.stream();
                    default:
                        return ((ComplicationLayoutEngine.ViewEntry) obj).mView;
                }
            }
        });
        final int i3 = 1;
        return (List) streamFlatMap.map(new Function() { // from class: com.android.systemui.complication.ComplicationLayoutEngine$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                switch (i3) {
                    case 0:
                        ComplicationLayoutEngine.PositionGroup positionGroup = (ComplicationLayoutEngine.PositionGroup) ((Map.Entry) obj).getValue();
                        positionGroup.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = positionGroup.mDirectionGroups.values().iterator();
                        while (it.hasNext()) {
                            arrayList.addAll(((ComplicationLayoutEngine.DirectionGroup) it.next()).mViews);
                        }
                        return arrayList.stream();
                    default:
                        return ((ComplicationLayoutEngine.ViewEntry) obj).mView;
                }
            }
        }).collect(Collectors.toList());
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mComplicationCollectionViewModel.mComplications.observe(this.mLifecycleOwner, this.mComplicationViewModelObserver);
        ArrayList arrayList = this.mFlows;
        View view = this.mView;
        Flow flow = ((ConfigurationInteractorImpl) this.mConfigurationInteractor).maxBounds;
        ComplicationHostViewController$$ExternalSyntheticLambda7 complicationHostViewController$$ExternalSyntheticLambda7 = new ComplicationHostViewController$$ExternalSyntheticLambda7(1);
        complicationHostViewController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.add(JavaAdapterKt.collectFlow$default(view, flow, complicationHostViewController$$ExternalSyntheticLambda7, this.mMainDispatcher, 16));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mComplicationCollectionViewModel.mComplications.removeObserver(this.mComplicationViewModelObserver);
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((DisposableHandle) obj).dispose();
        }
        this.mFlows.clear();
    }
}
