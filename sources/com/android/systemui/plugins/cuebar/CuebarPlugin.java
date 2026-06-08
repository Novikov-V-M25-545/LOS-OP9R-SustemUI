package com.android.systemui.plugins.cuebar;

import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
@Dependencies({@DependsOn(target = ActionModel.class), @DependsOn(target = IconModel.class)})
@ProvidesInterface(action = "com.android.systemui.action.PLUGIN_CUEBAR", version = 1)
public interface CuebarPlugin extends Plugin {
    public static final String ACTION = "com.android.systemui.action.PLUGIN_CUEBAR";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.PLUGIN_CUEBAR";
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
        @Deprecated
        public static List filterActions(CuebarPlugin cuebarPlugin, List list) {
            return CuebarPlugin.super.filterActions(list);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnNewActionsListener {
        void onNewActions(List list);
    }

    void addOnNewActionsListener(OnNewActionsListener onNewActionsListener);

    default List filterActions(List list) {
        return list;
    }
}
