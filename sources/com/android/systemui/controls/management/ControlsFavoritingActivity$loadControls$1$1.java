package com.android.systemui.controls.management;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager2.widget.ScrollEventAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.TooltipManager;
import com.android.systemui.controls.TooltipManager$show$1;
import com.android.systemui.controls.controller.ControlsControllerKt$createLoadDataObject$1;
import com.android.systemui.controls.management.AllModel;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$loadControls$1$1 implements Consumer {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ CharSequence $emptyZoneString;
    public /* synthetic */ ControlsFavoritingActivity this$0;

    /* JADX INFO: renamed from: com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $error;
        public /* synthetic */ SafeIconLoader $safeIconLoader;
        public /* synthetic */ int $structureIndex;
        public /* synthetic */ ControlsFavoritingActivity this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
            ViewPager2 viewPager2 = controlsFavoritingActivity.structurePager;
            if (viewPager2 == null) {
                viewPager2 = null;
            }
            viewPager2.setAdapter(new StructureAdapter(controlsFavoritingActivity.listOfStructures, ((UserTrackerImpl) controlsFavoritingActivity.userTracker).getUserId(), this.$safeIconLoader));
            ViewPager2 viewPager22 = this.this$0.structurePager;
            if (viewPager22 == null) {
                viewPager22 = null;
            }
            int i = this.$structureIndex;
            ScrollEventAdapter scrollEventAdapter = viewPager22.mFakeDragger.mScrollEventAdapter;
            viewPager22.setCurrentItemInternal(i);
            if (this.$error) {
                ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
                TextView textView = controlsFavoritingActivity2.statusText;
                if (textView == null) {
                    textView = null;
                }
                Resources resources = controlsFavoritingActivity2.getResources();
                Object obj = this.this$0.appName;
                if (obj == null) {
                    obj = "";
                }
                textView.setText(resources.getString(R.string.controls_favorite_load_error, obj));
                TextView textView2 = this.this$0.subtitleView;
                (textView2 != null ? textView2 : null).setVisibility(8);
                return;
            }
            if (this.this$0.listOfStructures.isEmpty()) {
                ControlsFavoritingActivity controlsFavoritingActivity3 = this.this$0;
                TextView textView3 = controlsFavoritingActivity3.statusText;
                if (textView3 == null) {
                    textView3 = null;
                }
                textView3.setText(controlsFavoritingActivity3.getResources().getString(R.string.controls_favorite_load_none));
                TextView textView4 = this.this$0.subtitleView;
                (textView4 != null ? textView4 : null).setVisibility(8);
                return;
            }
            TextView textView5 = this.this$0.statusText;
            if (textView5 == null) {
                textView5 = null;
            }
            textView5.setVisibility(8);
            ControlsFavoritingActivity controlsFavoritingActivity4 = this.this$0;
            ManagementPageIndicator managementPageIndicator = controlsFavoritingActivity4.pageIndicator;
            if (managementPageIndicator == null) {
                managementPageIndicator = null;
            }
            managementPageIndicator.setNumPages(controlsFavoritingActivity4.listOfStructures.size());
            ManagementPageIndicator managementPageIndicator2 = this.this$0.pageIndicator;
            if (managementPageIndicator2 == null) {
                managementPageIndicator2 = null;
            }
            managementPageIndicator2.setLocation(0.0f);
            ControlsFavoritingActivity controlsFavoritingActivity5 = this.this$0;
            ManagementPageIndicator managementPageIndicator3 = controlsFavoritingActivity5.pageIndicator;
            if (managementPageIndicator3 == null) {
                managementPageIndicator3 = null;
            }
            managementPageIndicator3.setVisibility(controlsFavoritingActivity5.listOfStructures.size() > 1 ? 0 : 4);
            ManagementPageIndicator managementPageIndicator4 = this.this$0.pageIndicator;
            if (managementPageIndicator4 == null) {
                managementPageIndicator4 = null;
            }
            Animator animatorEnterAnimation = ControlsAnimations.enterAnimation(managementPageIndicator4);
            final ControlsFavoritingActivity controlsFavoritingActivity6 = this.this$0;
            animatorEnterAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.management.ControlsFavoritingActivity$loadControls$1$1$2$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ManagementPageIndicator managementPageIndicator5 = controlsFavoritingActivity6.pageIndicator;
                    if (managementPageIndicator5 == null) {
                        managementPageIndicator5 = null;
                    }
                    if (managementPageIndicator5.getVisibility() == 0) {
                        ControlsFavoritingActivity controlsFavoritingActivity7 = controlsFavoritingActivity6;
                        if (controlsFavoritingActivity7.mTooltipManager != null) {
                            int[] iArr = new int[2];
                            ManagementPageIndicator managementPageIndicator6 = controlsFavoritingActivity7.pageIndicator;
                            if (managementPageIndicator6 == null) {
                                managementPageIndicator6 = null;
                            }
                            managementPageIndicator6.getLocationOnScreen(iArr);
                            int i2 = iArr[0];
                            ManagementPageIndicator managementPageIndicator7 = controlsFavoritingActivity6.pageIndicator;
                            if (managementPageIndicator7 == null) {
                                managementPageIndicator7 = null;
                            }
                            int width = (managementPageIndicator7.getWidth() / 2) + i2;
                            int i3 = iArr[1];
                            ManagementPageIndicator managementPageIndicator8 = controlsFavoritingActivity6.pageIndicator;
                            int height = (managementPageIndicator8 != null ? managementPageIndicator8 : null).getHeight() + i3;
                            TooltipManager tooltipManager = controlsFavoritingActivity6.mTooltipManager;
                            if (tooltipManager == null || tooltipManager.shown >= 2) {
                                return;
                            }
                            tooltipManager.textView.setText(R.string.controls_structure_tooltip);
                            int i4 = tooltipManager.shown + 1;
                            tooltipManager.shown = i4;
                            tooltipManager.preferenceStorer.invoke(Integer.valueOf(i4));
                            ViewGroup viewGroup = tooltipManager.layout;
                            TooltipManager$show$1 tooltipManager$show$1 = new TooltipManager$show$1();
                            tooltipManager$show$1.this$0 = tooltipManager;
                            tooltipManager$show$1.$x = width;
                            tooltipManager$show$1.$y = height;
                            VarHandle.storeStoreFence();
                            viewGroup.post(tooltipManager$show$1);
                        }
                    }
                }
            });
            animatorEnterAnimation.start();
            ViewPager2 viewPager23 = this.this$0.structurePager;
            ControlsAnimations.enterAnimation(viewPager23 != null ? viewPager23 : null).start();
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        Object obj2;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        ControlsControllerKt$createLoadDataObject$1 controlsControllerKt$createLoadDataObject$1 = (ControlsControllerKt$createLoadDataObject$1) obj;
        List list = controlsControllerKt$createLoadDataObject$1.allControls;
        List list2 = controlsControllerKt$createLoadDataObject$1.favoritesIds;
        boolean z = controlsControllerKt$createLoadDataObject$1.errorOnLoad;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            CharSequence structure = ((ControlStatus) next).control.getStructure();
            CharSequence charSequence = structure != null ? structure : "";
            Object arrayList = linkedHashMap.get(charSequence);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(charSequence, arrayList);
            }
            ((List) arrayList).add(next);
        }
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        CharSequence charSequence2 = this.$emptyZoneString;
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            CharSequence charSequence3 = (CharSequence) entry.getKey();
            List list3 = (List) entry.getValue();
            ControlsFavoritingActivity$controlsModelCallback$1 controlsFavoritingActivity$controlsModelCallback$1 = controlsFavoritingActivity.controlsModelCallback;
            AllModel allModel = new AllModel();
            allModel.controls = list3;
            allModel.emptyZoneString = charSequence2;
            allModel.controlsModelCallback = controlsFavoritingActivity$controlsModelCallback$1;
            HashSet hashSet = new HashSet();
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                hashSet.add(((ControlStatus) it3.next()).control.getControlId());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                if (hashSet.contains((String) obj3)) {
                    arrayList3.add(obj3);
                }
            }
            allModel.favoriteIds = new ArrayList(arrayList3);
            List list4 = allModel.controls;
            ArrayMap arrayMap = new ArrayMap();
            AllModel.OrderedMap orderedMap = new AllModel.OrderedMap();
            orderedMap.map = arrayMap;
            orderedMap.orderedKeys = new ArrayList();
            VarHandle.storeStoreFence();
            for (Object obj4 : list4) {
                CharSequence zone = ((ControlStatus) obj4).control.getZone();
                if (zone == null) {
                    zone = "";
                }
                Object arrayList4 = ((ArrayMap) orderedMap.map).get(zone);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    orderedMap.put(zone, arrayList4);
                }
                ((List) arrayList4).add(obj4);
            }
            ArrayList arrayList5 = new ArrayList();
            TransformingSequence transformingSequence = null;
            for (CharSequence charSequence4 : orderedMap.orderedKeys) {
                List list5 = list2;
                Iterator it4 = it2;
                CharSequence charSequence5 = charSequence2;
                TransformingSequence transformingSequence2 = new TransformingSequence(CollectionsKt.asSequence((Iterable) MapsKt.getValue(orderedMap, charSequence4)), new AllModel$$ExternalSyntheticLambda0());
                if (TextUtils.isEmpty(charSequence4)) {
                    transformingSequence = transformingSequence2;
                } else {
                    charSequence4.getClass();
                    arrayList5.add(new ZoneNameWrapper(charSequence4));
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList5, transformingSequence2);
                }
                it2 = it4;
                list2 = list5;
                charSequence2 = charSequence5;
            }
            List list6 = list2;
            Iterator it5 = it2;
            CharSequence charSequence6 = charSequence2;
            if (transformingSequence != null) {
                if (((ArrayMap) orderedMap.map).size() != 1) {
                    arrayList5.add(new ZoneNameWrapper(allModel.emptyZoneString));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList5, transformingSequence);
            }
            allModel.elements = arrayList5;
            VarHandle.storeStoreFence();
            StructureContainer structureContainer = new StructureContainer();
            structureContainer.structureName = charSequence3;
            structureContainer.model = allModel;
            VarHandle.storeStoreFence();
            arrayList2.add(structureContainer);
            it2 = it5;
            list2 = list6;
            charSequence2 = charSequence6;
        }
        ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = this.this$0.comparator;
        if (controlsFavoritingActivity$onCreate$$inlined$compareBy$1 == null) {
            controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = null;
        }
        controlsFavoritingActivity.listOfStructures = CollectionsKt.sortedWith(arrayList2, controlsFavoritingActivity$onCreate$$inlined$compareBy$1);
        ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
        Iterator it6 = controlsFavoritingActivity2.listOfStructures.iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (!it6.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.areEqual(((StructureContainer) it6.next()).structureName, controlsFavoritingActivity2.structureExtra)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            i2 = 0;
        }
        if (this.this$0.getIntent().getBooleanExtra("extra_single_structure", false)) {
            ControlsFavoritingActivity controlsFavoritingActivity3 = this.this$0;
            controlsFavoritingActivity3.listOfStructures = Collections.singletonList(controlsFavoritingActivity3.listOfStructures.get(i2));
        }
        List currentServices = ((ControlsListingControllerImpl) this.this$0.controlsListingController).getCurrentServices();
        ComponentName componentName = this.$componentName;
        Iterator it7 = currentServices.iterator();
        while (true) {
            if (!it7.hasNext()) {
                obj2 = null;
                break;
            }
            Object next2 = it7.next();
            if (Intrinsics.areEqual(((ControlsServiceInfo) next2).componentName, componentName)) {
                obj2 = next2;
                break;
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) obj2;
        if (controlsServiceInfo != null && (serviceInfo = controlsServiceInfo.serviceInfo) != null && (applicationInfo = serviceInfo.applicationInfo) != null) {
            i = applicationInfo.uid;
        }
        String packageName = this.$componentName.getPackageName();
        ControlsFavoritingActivity controlsFavoritingActivity4 = this.this$0;
        SafeIconLoader safeIconLoaderCreate = controlsFavoritingActivity4.safeIconLoaderFactory.create(i, packageName, ((UserTrackerImpl) controlsFavoritingActivity4.userTracker).getUserId());
        ControlsFavoritingActivity controlsFavoritingActivity5 = this.this$0;
        Executor executor = controlsFavoritingActivity5.executor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = controlsFavoritingActivity5;
        anonymousClass2.$safeIconLoader = safeIconLoaderCreate;
        anonymousClass2.$structureIndex = i2;
        anonymousClass2.$error = z;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass2);
    }
}
