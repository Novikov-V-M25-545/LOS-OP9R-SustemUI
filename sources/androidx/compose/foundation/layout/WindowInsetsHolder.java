package androidx.compose.foundation.layout;

import android.view.View;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsHolder {
    public static final Companion Companion = null;
    public static final WeakHashMap viewMap = new WeakHashMap();
    public int accessCount;
    public final AndroidWindowInsets captionBar = Companion.access$systemInsets(4, "captionBar");
    public final ValueInsets captionBarIgnoringVisibility;
    public final boolean consumes;
    public final AndroidWindowInsets displayCutout;
    public final AndroidWindowInsets ime;
    public final ValueInsets imeAnimationSource;
    public final ValueInsets imeAnimationTarget;
    public final InsetsListener insetsListener;
    public final AndroidWindowInsets mandatorySystemGestures;
    public final AndroidWindowInsets navigationBars;
    public final ValueInsets navigationBarsIgnoringVisibility;
    public final UnionInsets safeContent;
    public final UnionInsets safeDrawing;
    public final UnionInsets safeGestures;
    public final AndroidWindowInsets statusBars;
    public final ValueInsets statusBarsIgnoringVisibility;
    public final AndroidWindowInsets systemBars;
    public final ValueInsets systemBarsIgnoringVisibility;
    public final AndroidWindowInsets systemGestures;
    public final AndroidWindowInsets tappableElement;
    public final ValueInsets tappableElementIgnoringVisibility;
    public final ValueInsets waterfall;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final AndroidWindowInsets access$systemInsets(int i, String str) {
            Companion companion = WindowInsetsHolder.Companion;
            AndroidWindowInsets androidWindowInsets = new AndroidWindowInsets();
            androidWindowInsets.type = i;
            androidWindowInsets.name = str;
            androidWindowInsets.insets$delegate = SnapshotStateKt.mutableStateOf$default(Insets.NONE);
            androidWindowInsets.isVisible$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
            VarHandle.storeStoreFence();
            return androidWindowInsets;
        }

        public static final ValueInsets access$valueInsetsIgnoringVisibility(int i, String str) {
            Companion companion = WindowInsetsHolder.Companion;
            InsetsValues insetsValues = new InsetsValues();
            insetsValues.left = 0;
            insetsValues.top = 0;
            insetsValues.right = 0;
            insetsValues.bottom = 0;
            VarHandle.storeStoreFence();
            ValueInsets valueInsets = new ValueInsets();
            valueInsets.name = str;
            valueInsets.value$delegate = SnapshotStateKt.mutableStateOf$default(insetsValues);
            VarHandle.storeStoreFence();
            return valueInsets;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static androidx.compose.foundation.layout.WindowInsetsHolder current(androidx.compose.runtime.Composer r4) {
            /*
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto Lb
                java.lang.String r0 = "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:549)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r0)
            Lb:
                androidx.compose.runtime.StaticProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalView
                java.lang.Object r0 = r4.consume(r0)
                android.view.View r0 = (android.view.View) r0
                java.util.WeakHashMap r1 = androidx.compose.foundation.layout.WindowInsetsHolder.viewMap
                monitor-enter(r1)
                java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L25
                if (r2 != 0) goto L27
                androidx.compose.foundation.layout.WindowInsetsHolder r2 = new androidx.compose.foundation.layout.WindowInsetsHolder     // Catch: java.lang.Throwable -> L25
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L25
                r1.put(r0, r2)     // Catch: java.lang.Throwable -> L25
                goto L27
            L25:
                r4 = move-exception
                goto L5f
            L27:
                androidx.compose.foundation.layout.WindowInsetsHolder r2 = (androidx.compose.foundation.layout.WindowInsetsHolder) r2     // Catch: java.lang.Throwable -> L25
                monitor-exit(r1)
                boolean r1 = r4.changedInstance(r2)
                boolean r3 = r4.changedInstance(r0)
                r1 = r1 | r3
                java.lang.Object r3 = r4.rememberedValue()
                if (r1 != 0) goto L41
                androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r1 = r1.getEmpty()
                if (r3 != r1) goto L50
            L41:
                androidx.compose.foundation.layout.WindowInsetsHolder$Companion$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.layout.WindowInsetsHolder$Companion$$ExternalSyntheticLambda0
                r3.<init>()
                r3.f$0 = r2
                r3.f$1 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r4.updateRememberedValue(r3)
            L50:
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                androidx.compose.runtime.EffectsKt.DisposableEffect(r2, r3, r4)
                boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r4 == 0) goto L5e
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            L5e:
                return r2
            L5f:
                monitor-exit(r1)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current(androidx.compose.runtime.Composer):androidx.compose.foundation.layout.WindowInsetsHolder");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowInsetsHolder(View view) {
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets = Companion.access$systemInsets(128, "displayCutout");
        this.displayCutout = androidWindowInsetsAccess$systemInsets;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets2 = Companion.access$systemInsets(8, "ime");
        this.ime = androidWindowInsetsAccess$systemInsets2;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets3 = Companion.access$systemInsets(32, "mandatorySystemGestures");
        this.mandatorySystemGestures = androidWindowInsetsAccess$systemInsets3;
        this.navigationBars = Companion.access$systemInsets(2, "navigationBars");
        this.statusBars = Companion.access$systemInsets(1, "statusBars");
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets4 = Companion.access$systemInsets(519, "systemBars");
        this.systemBars = androidWindowInsetsAccess$systemInsets4;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets5 = Companion.access$systemInsets(16, "systemGestures");
        this.systemGestures = androidWindowInsetsAccess$systemInsets5;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets6 = Companion.access$systemInsets(64, "tappableElement");
        this.tappableElement = androidWindowInsetsAccess$systemInsets6;
        InsetsValues insetsValues = new InsetsValues();
        insetsValues.left = 0;
        insetsValues.top = 0;
        insetsValues.right = 0;
        insetsValues.bottom = 0;
        VarHandle.storeStoreFence();
        ValueInsets valueInsets = new ValueInsets();
        valueInsets.name = "waterfall";
        valueInsets.value$delegate = SnapshotStateKt.mutableStateOf$default(insetsValues);
        VarHandle.storeStoreFence();
        this.waterfall = valueInsets;
        UnionInsets unionInsetsUnion = WindowInsetsKt.union(WindowInsetsKt.union(androidWindowInsetsAccess$systemInsets4, androidWindowInsetsAccess$systemInsets2), androidWindowInsetsAccess$systemInsets);
        this.safeDrawing = unionInsetsUnion;
        UnionInsets unionInsetsUnion2 = WindowInsetsKt.union(WindowInsetsKt.union(WindowInsetsKt.union(androidWindowInsetsAccess$systemInsets6, androidWindowInsetsAccess$systemInsets3), androidWindowInsetsAccess$systemInsets5), valueInsets);
        this.safeGestures = unionInsetsUnion2;
        this.safeContent = WindowInsetsKt.union(unionInsetsUnion, unionInsetsUnion2);
        this.captionBarIgnoringVisibility = Companion.access$valueInsetsIgnoringVisibility(4, "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = Companion.access$valueInsetsIgnoringVisibility(2, "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = Companion.access$valueInsetsIgnoringVisibility(1, "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = Companion.access$valueInsetsIgnoringVisibility(519, "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = Companion.access$valueInsetsIgnoringVisibility(64, "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = Companion.access$valueInsetsIgnoringVisibility(8, "imeAnimationTarget");
        this.imeAnimationSource = Companion.access$valueInsetsIgnoringVisibility(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : 0;
        this.consumes = zBooleanValue;
        InsetsListener insetsListener = new InsetsListener(!zBooleanValue);
        insetsListener.composeInsets = this;
        VarHandle.storeStoreFence();
        this.insetsListener = insetsListener;
    }

    public static void update$default(WindowInsetsHolder windowInsetsHolder, WindowInsetsCompat windowInsetsCompat) {
        boolean z = false;
        windowInsetsHolder.captionBar.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.ime.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.displayCutout.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.navigationBars.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.statusBars.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.systemBars.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.systemGestures.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.tappableElement.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.mandatorySystemGestures.update$foundation_layout(windowInsetsCompat, 0);
        windowInsetsHolder.captionBarIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsetsIgnoringVisibility(4)));
        windowInsetsHolder.navigationBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsetsIgnoringVisibility(2)));
        windowInsetsHolder.statusBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsetsIgnoringVisibility(1)));
        windowInsetsHolder.systemBarsIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsetsIgnoringVisibility(519)));
        windowInsetsHolder.tappableElementIgnoringVisibility.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(windowInsetsCompat.mImpl.getInsetsIgnoringVisibility(64)));
        DisplayCutoutCompat displayCutout = windowInsetsCompat.mImpl.getDisplayCutout();
        if (displayCutout != null) {
            windowInsetsHolder.waterfall.setValue$foundation_layout(WindowInsets_androidKt.toInsetsValues(Insets.toCompatInsets(displayCutout.mDisplayCutout.getWaterfallInsets())));
        }
        synchronized (SnapshotKt.lock) {
            MutableScatterSet mutableScatterSet = SnapshotKt.globalSnapshot.modified;
            if (mutableScatterSet != null) {
                if (mutableScatterSet.isNotEmpty()) {
                    z = true;
                }
            }
        }
        if (z) {
            SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
        }
    }
}
