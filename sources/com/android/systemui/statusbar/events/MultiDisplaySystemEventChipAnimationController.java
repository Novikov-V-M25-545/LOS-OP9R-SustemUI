package com.android.systemui.statusbar.events;

import android.view.Display;
import android.window.DesktopExperienceFlags;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorSet;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.data.repository.SystemEventChipAnimationControllerStoreImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplaySystemEventChipAnimationController implements SystemEventChipAnimationController {
    public final SystemEventChipAnimationControllerStoreImpl controllerStore;
    public final DisplayRepositoryImpl displayRepository;

    public MultiDisplaySystemEventChipAnimationController(DisplayRepositoryImpl displayRepositoryImpl, SystemEventChipAnimationControllerStoreImpl systemEventChipAnimationControllerStoreImpl) {
        this.displayRepository = displayRepositoryImpl;
        this.controllerStore = systemEventChipAnimationControllerStoreImpl;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.".toString());
        }
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void announceForAccessibility(String str) {
        Iterator it = controllersForAllDisplays().iterator();
        while (it.hasNext()) {
            ((SystemEventChipAnimationController) it.next()).announceForAccessibility(str);
        }
    }

    public final List controllersForAllDisplays() {
        Iterable iterable = (Iterable) this.displayRepository.displayRepositoryFromLib.getDisplays().getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            SystemEventChipAnimationController systemEventChipAnimationController = (SystemEventChipAnimationController) this.controllerStore.forDisplay(((Display) it.next()).getDisplayId());
            if (systemEventChipAnimationController != null) {
                arrayList.add(systemEventChipAnimationController);
            }
        }
        return arrayList;
    }

    public final void forEachController(Function1 function1) {
        Iterator it = controllersForAllDisplays().iterator();
        while (it.hasNext()) {
            function1.invoke((SystemEventChipAnimationController) it.next());
        }
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationBegin() {
        List listControllersForAllDisplays = controllersForAllDisplays();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listControllersForAllDisplays, 10));
        Iterator it = listControllersForAllDisplays.iterator();
        while (it.hasNext()) {
            arrayList.add(((SystemEventChipAnimationController) it.next()).onSystemEventAnimationBegin());
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemEventAnimationFinish(boolean z) {
        List listControllersForAllDisplays = controllersForAllDisplays();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listControllersForAllDisplays, 10));
        Iterator it = listControllersForAllDisplays.iterator();
        while (it.hasNext()) {
            arrayList.add(((SystemEventChipAnimationController) it.next()).onSystemEventAnimationFinish(z));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void prepareChipAnimation(Function1 function1) {
        MultiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda0 multiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda0 = new MultiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda0();
        multiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        forEachController(multiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void stop() {
        forEachController(new MultiDisplaySystemEventChipAnimationController$$ExternalSyntheticLambda1());
    }
}
