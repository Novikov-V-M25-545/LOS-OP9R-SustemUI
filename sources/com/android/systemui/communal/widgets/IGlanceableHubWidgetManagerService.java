package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.os.IInterface;
import android.os.UserHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface IGlanceableHubWidgetManagerService extends IInterface {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface IConfigureWidgetCallback extends IInterface {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface IResultReceiver extends IInterface {
            void onResult(boolean z);
        }

        void onConfigureWidget(int i, IResultReceiver iResultReceiver);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface IGlanceableHubWidgetsListener extends IInterface {
        void onWidgetsUpdated(List list);
    }

    void addWidget(ComponentName componentName, UserHandle userHandle, int i, IConfigureWidgetCallback iConfigureWidgetCallback);

    void addWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener);

    void deleteWidget(int i);

    void removeWidgetsListener(IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener);

    void resizeWidget(int i, int i2, int[] iArr, int[] iArr2);

    void updateWidgetOrder(int[] iArr, int[] iArr2);
}
