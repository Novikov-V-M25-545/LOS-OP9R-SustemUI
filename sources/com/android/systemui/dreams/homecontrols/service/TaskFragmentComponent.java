package com.android.systemui.dreams.homecontrols.service;

import android.app.Activity;
import android.os.Binder;
import android.window.TaskFragmentInfo;
import android.window.TaskFragmentOperation;
import android.window.TaskFragmentOrganizer;
import android.window.TaskFragmentTransaction;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TaskFragmentComponent {
    public Activity activity;
    public Binder fragmentToken;
    public Function0 hide;
    public Function1 onCreateCallback;
    public Function1 onInfoChangedCallback;
    public Organizer organizer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Organizer extends TaskFragmentOrganizer {
        public WeakReference component;

        public final void onTransactionReady(TaskFragmentTransaction taskFragmentTransaction) {
            TaskFragmentComponent taskFragmentComponent = (TaskFragmentComponent) this.component.get();
            if (taskFragmentComponent != null) {
                Function0 function0 = taskFragmentComponent.hide;
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                for (TaskFragmentTransaction.Change change : taskFragmentTransaction.getChanges()) {
                    TaskFragmentInfo taskFragmentInfo = change.getTaskFragmentInfo();
                    if (taskFragmentInfo != null && Intrinsics.areEqual(taskFragmentInfo.getFragmentToken(), taskFragmentComponent.fragmentToken)) {
                        switch (change.getType()) {
                            case 1:
                                windowContainerTransaction.addTaskFragmentOperation(taskFragmentComponent.fragmentToken, new TaskFragmentOperation.Builder(1002).build());
                                taskFragmentComponent.onCreateCallback.invoke(taskFragmentInfo);
                                break;
                            case 2:
                                taskFragmentComponent.onInfoChangedCallback.invoke(taskFragmentInfo);
                                break;
                            case 3:
                                function0.invoke();
                                break;
                            case 4:
                            case 6:
                                break;
                            case 5:
                                function0.invoke();
                                break;
                            default:
                                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(change.getType(), "Unknown TaskFragmentEvent="));
                        }
                    }
                }
                taskFragmentComponent.organizer.onTransactionHandled(taskFragmentTransaction.getTransactionToken(), windowContainerTransaction, 6, false);
            }
        }
    }
}
