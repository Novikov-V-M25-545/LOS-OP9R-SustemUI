package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionCornerRepositoryImpl {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DEBOUNCE_DELAY;
    public ReadonlyStateFlow actionCornerState;
    public DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;

    static {
        int i = Duration.$r8$clinit;
        DEBOUNCE_DELAY = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
    }
}
