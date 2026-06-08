package com.android.systemui.keyguard.ui.preview;

import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.view.View;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PreviewLifecycleObserver implements Handler.Callback, IBinder.DeathRecipient {
    public boolean isDestroyedOrDestroying;
    public CoroutineDispatcher mainDispatcher;
    public Function1 onDestroy;
    public KeyguardPreview preview;
    public KeyguardPreviewRenderer renderer;
    public KeyguardPreviewRepository repository;
    public CoroutineScope scope;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Function1 function1 = this.onDestroy;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        KeyguardPreviewRenderer keyguardPreviewRenderer;
        KeyguardPreviewRenderer keyguardPreviewRenderer2;
        if (!this.isDestroyedOrDestroying) {
            KeyguardPreviewRenderer keyguardPreviewRenderer3 = this.renderer;
            if (keyguardPreviewRenderer3 != null) {
                KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = keyguardPreviewRenderer3.quickAffordancesCombinedViewModel;
                Function1 function1 = this.onDestroy;
                if (function1 != null) {
                    int i = message.what;
                    if (i == 214) {
                        String string = message.getData().getString("initially_selected_slot_id");
                        keyguardQuickAffordancesCombinedViewModel.enablePreviewMode(string != null ? string : "bottom_start", true);
                        return true;
                    }
                    if (i == 707) {
                        keyguardQuickAffordancesCombinedViewModel.previewAffordances.setValue(MapsKt.emptyMap());
                        keyguardQuickAffordancesCombinedViewModel.enablePreviewMode(null, false);
                        return true;
                    }
                    if (i == 1111) {
                        boolean z = message.getData().getBoolean("hide_smart_space");
                        Handler handler = keyguardPreviewRenderer3.mainHandler;
                        KeyguardPreviewRenderer$hideSmartspace$1 keyguardPreviewRenderer$hideSmartspace$1 = new KeyguardPreviewRenderer$hideSmartspace$1();
                        keyguardPreviewRenderer$hideSmartspace$1.this$0 = keyguardPreviewRenderer3;
                        keyguardPreviewRenderer$hideSmartspace$1.$hide = z;
                        VarHandle.storeStoreFence();
                        handler.post(keyguardPreviewRenderer$hideSmartspace$1);
                        return true;
                    }
                    if (i == 1119) {
                        String string2 = message.getData().getString("clock_size");
                        if (string2 != null) {
                            ClockSizeSetting clockSizeSetting = string2.equals("clock_size_dynamic") ? ClockSizeSetting.DYNAMIC : string2.equals("clock_size_small") ? ClockSizeSetting.SMALL : null;
                            if (clockSizeSetting != null) {
                                StateFlowImpl stateFlowImpl = this.repository.requestedClockSize;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, clockSizeSetting);
                                KeyguardPreviewRenderer keyguardPreviewRenderer4 = this.renderer;
                                if (keyguardPreviewRenderer4 != null) {
                                    int iOrdinal = clockSizeSetting.ordinal();
                                    if (iOrdinal != 0) {
                                        if (iOrdinal != 1) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        View view = keyguardPreviewRenderer4.largeDateView;
                                        if (view != null) {
                                            KeyguardPreviewRenderer$render$1 keyguardPreviewRenderer$render$1 = new KeyguardPreviewRenderer$render$1(3);
                                            keyguardPreviewRenderer$render$1.this$0 = keyguardPreviewRenderer4;
                                            VarHandle.storeStoreFence();
                                            view.post(keyguardPreviewRenderer$render$1);
                                            return true;
                                        }
                                    } else if (keyguardPreviewRenderer4.clockViewModel.shouldSmallDateWeatherBeBelowLargeClock()) {
                                        View view2 = keyguardPreviewRenderer4.largeDateView;
                                        if (view2 != null) {
                                            KeyguardPreviewRenderer$render$1 keyguardPreviewRenderer$render$12 = new KeyguardPreviewRenderer$render$1(1);
                                            keyguardPreviewRenderer$render$12.this$0 = keyguardPreviewRenderer4;
                                            VarHandle.storeStoreFence();
                                            view2.post(keyguardPreviewRenderer$render$12);
                                            return true;
                                        }
                                    } else {
                                        View view3 = keyguardPreviewRenderer4.largeDateView;
                                        if (view3 != null) {
                                            KeyguardPreviewRenderer$render$1 keyguardPreviewRenderer$render$13 = new KeyguardPreviewRenderer$render$1(2);
                                            keyguardPreviewRenderer$render$13.this$0 = keyguardPreviewRenderer4;
                                            VarHandle.storeStoreFence();
                                            view3.post(keyguardPreviewRenderer$render$13);
                                        }
                                    }
                                }
                            }
                        }
                    } else if (i == 1337) {
                        String string3 = message.getData().getString("slot_id");
                        if (string3 != null && (keyguardPreviewRenderer = this.renderer) != null) {
                            StateFlowImpl stateFlowImpl2 = keyguardPreviewRenderer.quickAffordancesCombinedViewModel.selectedPreviewSlotId;
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, string3);
                            return true;
                        }
                    } else {
                        if (i != 1988) {
                            ((KeyguardRemotePreviewManager.AnonymousClass1) function1).invoke(this);
                            return true;
                        }
                        String string4 = message.getData().getString("slot_id");
                        String string5 = message.getData().getString("quick_affordance_id");
                        if (string4 != null && string5 != null && (keyguardPreviewRenderer2 = this.renderer) != null) {
                            KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel2 = keyguardPreviewRenderer2.quickAffordancesCombinedViewModel;
                            KeyguardQuickAffordancePosition.Companion.getClass();
                            KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = string4.equals("bottom_start") ? KeyguardQuickAffordancePosition.BOTTOM_START : string4.equals("bottom_end") ? KeyguardQuickAffordancePosition.BOTTOM_END : null;
                            if (keyguardQuickAffordancePosition != null) {
                                StateFlowImpl stateFlowImpl3 = keyguardQuickAffordancesCombinedViewModel2.previewAffordances;
                                LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl3.getValue());
                                linkedHashMap.put(keyguardQuickAffordancePosition, string5);
                                stateFlowImpl3.updateState(null, new HashMap(linkedHashMap));
                                return true;
                            }
                        }
                    }
                }
            }
            Log.wtf("KeyguardRemotePreviewManager", "Renderer/onDestroy should not be null.");
            return true;
        }
        return true;
    }

    public static /* synthetic */ void getOnDestroy$annotations() {
    }

    public static /* synthetic */ void getRenderer$annotations() {
    }
}
