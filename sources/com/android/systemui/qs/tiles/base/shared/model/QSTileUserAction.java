package com.android.systemui.qs.tiles.base.shared.model;

import com.android.systemui.animation.Expandable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface QSTileUserAction {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Click implements QSTileUserAction {
        public final Expandable expandable;

        public Click(Expandable expandable) {
            this.expandable = expandable;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LongClick implements QSTileUserAction {
        public final Expandable expandable;

        public LongClick(Expandable expandable) {
            this.expandable = expandable;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ToggleClick implements QSTileUserAction {
        public final Expandable expandable;

        public ToggleClick(Expandable expandable) {
            this.expandable = expandable;
        }
    }
}
