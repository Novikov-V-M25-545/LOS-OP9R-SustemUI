package com.android.systemui.display.domain.interactor;

import android.content.Context;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.display.data.repository.DisplayStateRepositoryImpl;
import com.android.systemui.unfold.compat.ScreenSizeFoldProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayStateInteractorImpl implements DisplayStateInteractor {
    public final ReadonlyStateFlow currentRotation;
    public final Flow displayChanges;
    public final StateFlow isDefaultDisplayOff;
    public final ReadonlyStateFlow isInRearDisplayMode;
    public final ReadonlyStateFlow isLargeScreen;
    public final ReadonlyStateFlow isWideScreen;
    public final ScreenSizeFoldProvider screenSizeFoldProvider;

    public DisplayStateInteractorImpl(CoroutineScope coroutineScope, Context context, Executor executor, DisplayStateRepository displayStateRepository, DisplayRepositoryImpl displayRepositoryImpl) {
        ScreenSizeFoldProvider screenSizeFoldProvider = new ScreenSizeFoldProvider();
        screenSizeFoldProvider.callbacks = new ArrayList();
        screenSizeFoldProvider.onConfigurationChange(context.getResources().getConfiguration());
        this.screenSizeFoldProvider = screenSizeFoldProvider;
        this.displayChanges = displayRepositoryImpl.displayRepositoryFromLib.getDisplayChangeEvent();
        FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new DisplayStateInteractorImpl$isFolded$1(this, executor, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        DisplayStateRepositoryImpl displayStateRepositoryImpl = (DisplayStateRepositoryImpl) displayStateRepository;
        this.isInRearDisplayMode = displayStateRepositoryImpl.isInRearDisplayMode;
        this.currentRotation = displayStateRepositoryImpl.currentRotation;
        this.isDefaultDisplayOff = displayRepositoryImpl.displayRepositoryFromLib.getDefaultDisplayOff();
        this.isLargeScreen = displayStateRepositoryImpl.isLargeScreen;
        this.isWideScreen = displayStateRepositoryImpl.isWideScreen;
    }
}
