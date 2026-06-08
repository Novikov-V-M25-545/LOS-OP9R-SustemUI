package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class DozeSuspendScreenStatePreventingAdapter extends DozeMachine.Service.Delegate {
    public DozeSuspendScreenStatePreventingAdapter(DozeMachine.Service service) {
        super(service);
    }

    @Override // com.android.systemui.doze.DozeMachine.Service.Delegate, com.android.systemui.doze.DozeMachine.Service
    public final void setDozeScreenState(int i) {
        if (i == 4) {
            i = 3;
        }
        super.setDozeScreenState(i);
    }
}
