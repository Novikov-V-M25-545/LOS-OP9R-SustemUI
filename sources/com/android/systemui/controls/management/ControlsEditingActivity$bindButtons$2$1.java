package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsControllerImpl$removeFavorites$1;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsEditingActivity$bindButtons$2$1 implements View.OnClickListener {
    public /* synthetic */ ControlsEditingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsEditingActivity controlsEditingActivity = this.this$0;
        ControlsControllerImpl controlsControllerImpl = controlsEditingActivity.controller;
        ComponentName componentName = controlsEditingActivity.component;
        if (componentName == null) {
            componentName = null;
        }
        CharSequence charSequence = controlsEditingActivity.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        FavoritesModel favoritesModel = controlsEditingActivity.model;
        FavoritesModel favoritesModel2 = favoritesModel != null ? favoritesModel : null;
        List listTake = CollectionsKt.take(favoritesModel2.elements, favoritesModel2.dividerPosition);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList.add(((ControlInfoWrapper) ((ElementWrapper) it.next())).controlInfo);
        }
        StructureInfo structureInfo = new StructureInfo(componentName, charSequence, arrayList);
        if (controlsControllerImpl.confirmAvailability()) {
            DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
            ControlsControllerImpl$removeFavorites$1 controlsControllerImpl$removeFavorites$1 = new ControlsControllerImpl$removeFavorites$1(3);
            controlsControllerImpl$removeFavorites$1.$componentName = structureInfo;
            controlsControllerImpl$removeFavorites$1.this$0 = controlsControllerImpl;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$removeFavorites$1);
        }
        this.this$0.startActivity(new Intent(this.this$0.getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(this.this$0, new Pair[0]).toBundle());
        this.this$0.animateExitAndFinish();
    }
}
