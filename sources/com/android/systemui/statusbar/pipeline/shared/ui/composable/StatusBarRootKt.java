package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.graphics.Rect;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarRootKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void StatusBarRoot(android.view.ViewGroup r30, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel.HomeStatusBarViewModelFactory r31, com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder r32, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder r33, com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.Factory r34, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass13 r35, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass12 r36, com.android.systemui.statusbar.phone.ui.TintedIconManager.Factory r37, com.android.systemui.statusbar.phone.ui.StatusBarIconController r38, com.android.systemui.statusbar.phone.ongoingcall.OngoingCallController r39, com.android.systemui.plugins.DarkIconDispatcher r40, com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor r41, com.android.systemui.media.controls.ui.controller.MediaHierarchyManager r42, com.android.systemui.media.controls.ui.view.MediaHost r43, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 r44, com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.Factory r45, com.android.systemui.statusbar.core.StatusBarInitializerImpl$$ExternalSyntheticLambda0 r46, androidx.compose.ui.Modifier r47, androidx.compose.runtime.Composer r48, int r49) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt.StatusBarRoot(android.view.ViewGroup, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel$HomeStatusBarViewModelFactory, com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder, com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$Factory, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIDisplaySubcomponentImpl$SwitchingProvider$13, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIDisplaySubcomponentImpl$SwitchingProvider$12, com.android.systemui.statusbar.phone.ui.TintedIconManager$Factory, com.android.systemui.statusbar.phone.ui.StatusBarIconController, com.android.systemui.statusbar.phone.ongoingcall.OngoingCallController, com.android.systemui.plugins.DarkIconDispatcher, com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor, com.android.systemui.media.controls.ui.controller.MediaHierarchyManager, com.android.systemui.media.controls.ui.view.MediaHost, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$14, com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel$Factory, com.android.systemui.statusbar.core.StatusBarInitializerImpl$$ExternalSyntheticLambda0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final float chipsMaxWidth(List list, Rect rect, Rect rect2, Rect rect3, boolean z, float f) {
        int iMin;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Rect) obj).isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (Rect.intersects((Rect) obj2, rect)) {
                arrayList2.add(obj2);
            }
        }
        if (rect2.isEmpty()) {
            rect2 = rect3;
        }
        Integer numValueOf = null;
        if (z) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((Rect) it.next()).right);
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((Rect) it.next()).right);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            }
            iMin = rect2.left - Math.max(numValueOf != null ? numValueOf.intValue() : ConstraintSet.Layout.UNSET_GONE_MARGIN, rect.left);
        } else {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((Rect) it2.next()).left);
                while (it2.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(((Rect) it2.next()).left);
                    if (numValueOf.compareTo(numValueOf3) > 0) {
                        numValueOf = numValueOf3;
                    }
                }
            }
            iMin = Math.min(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE, rect.right) - rect2.right;
        }
        return Dp.m739constructorimpl((iMin >= 0 ? iMin : 0) / f);
    }
}
