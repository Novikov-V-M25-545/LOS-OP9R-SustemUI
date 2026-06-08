package com.android.systemui.display.data.repository;

import android.view.Display;
import com.android.app.displaylib.DisplayRepository;
import com.android.app.displaylib.DisplaysWithDecorationsRepository;
import com.android.systemui.display.flags.WmCallbackForSysDecorFlag;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl implements DisplayRepository, DisplaysWithDecorationsRepository {
    public final /* synthetic */ DisplaysWithDecorationsRepository $$delegate_1;
    public final DisplayRepository displayRepositoryFromLib;

    public DisplayRepositoryImpl(DisplayRepository displayRepository, DisplaysWithDecorationsRepository displaysWithDecorationsRepository, DisplaysWithDecorationsRepository displaysWithDecorationsRepository2) {
        this.$$delegate_1 = WmCallbackForSysDecorFlag.isEnabled() ? displaysWithDecorationsRepository2 : displaysWithDecorationsRepository;
        this.displayRepositoryFromLib = displayRepository;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final boolean containsDisplay(int i) {
        return this.displayRepositoryFromLib.containsDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDefaultDisplayOff() {
        return this.displayRepositoryFromLib.getDefaultDisplayOff();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Display getDisplay(int i) {
        return this.displayRepositoryFromLib.getDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayAdditionEvent() {
        return this.displayRepositoryFromLib.getDisplayAdditionEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayChangeEvent() {
        return this.displayRepositoryFromLib.getDisplayChangeEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDisplayIds() {
        return this.displayRepositoryFromLib.getDisplayIds();
    }

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    public final StateFlow getDisplayIdsWithSystemDecorations() {
        return this.$$delegate_1.getDisplayIdsWithSystemDecorations();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayRemovalEvent() {
        return this.displayRepositoryFromLib.getDisplayRemovalEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDisplays() {
        return this.displayRepositoryFromLib.getDisplays();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getPendingDisplay() {
        return this.displayRepositoryFromLib.getPendingDisplay();
    }
}
