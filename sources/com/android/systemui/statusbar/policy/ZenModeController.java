package com.android.systemui.statusbar.policy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ZenModeController extends CallbackController {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onConfigChanged() {
        }

        default void onConsolidatedPolicyChanged() {
        }

        default void onNextAlarmChanged() {
        }

        default void onZenChanged() {
        }
    }
}
