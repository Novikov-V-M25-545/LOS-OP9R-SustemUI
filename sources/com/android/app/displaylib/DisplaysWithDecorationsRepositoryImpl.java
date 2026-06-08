package com.android.app.displaylib;

import android.view.IWindowManager;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryImpl implements DisplaysWithDecorationsRepository {
    public CallbackFlowBuilder decorationEvents;
    public ReadonlyStateFlow displayIdsWithSystemDecorations;
    public IWindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Event {
        public final int displayId;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Add extends Event {
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Remove extends Event {
        }

        public Event(int i) {
            this.displayId = i;
        }
    }

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    public final StateFlow getDisplayIdsWithSystemDecorations() {
        return this.displayIdsWithSystemDecorations;
    }
}
