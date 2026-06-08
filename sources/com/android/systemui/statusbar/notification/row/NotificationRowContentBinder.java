package com.android.systemui.statusbar.notification.row;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NotificationRowContentBinder {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BindParams {
        public boolean isMinimized;
        public int redactionType;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface InflationCallback {
        default void handleInflationException(Exception exc) {
            handleInflationException$1(exc);
        }

        void handleInflationException$1(Exception exc);

        void onAsyncInflationFinished();

        default void onAsyncInflationFinished$1() {
            onAsyncInflationFinished();
        }
    }

    void setInflateSynchronously(boolean z);
}
