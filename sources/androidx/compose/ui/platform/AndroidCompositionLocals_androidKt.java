package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMapKt;
import androidx.compose.runtime.ComputedProvidableCompositionLocal;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.res.ImageVectorCache;
import androidx.compose.ui.res.ResourceIdCache;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.compose.LocalSavedStateRegistryOwnerKt;
import androidx.savedstate.internal.SavedStateRegistryImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final DynamicProvidableCompositionLocal LocalConfiguration = CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalConfiguration");
            throw null;
        }
    });
    public static final StaticProvidableCompositionLocal LocalContext = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalContext");
            throw null;
        }
    });
    public static final ComputedProvidableCompositionLocal LocalResources = CompositionLocalKt.compositionLocalWithComputedDefaultOf(new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalResources$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) obj;
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalConfiguration;
            persistentCompositionLocalHashMap.getClass();
            CompositionLocalMapKt.read(persistentCompositionLocalHashMap, dynamicProvidableCompositionLocal);
            return ((Context) CompositionLocalMapKt.read(persistentCompositionLocalHashMap, AndroidCompositionLocals_androidKt.LocalContext)).getResources();
        }
    });
    public static final StaticProvidableCompositionLocal LocalImageVectorCache = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalImageVectorCache");
            throw null;
        }
    });
    public static final StaticProvidableCompositionLocal LocalResourceIdCache = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalResourceIdCache$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalResourceIdCache");
            throw null;
        }
    });
    public static final StaticProvidableCompositionLocal LocalView = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalView");
            throw null;
        }
    });

    public static final void ProvideAndroidCompositionLocals(final AndroidComposeView androidComposeView, final Function2 function2, Composer composer, final int i) {
        Object noHapticFeedback;
        LinkedHashMap linkedHashMap;
        final boolean z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-520299287);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(androidComposeView) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            final Context context = androidComposeView.getContext();
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(new Configuration(context.getResources().getConfiguration()));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        MutableState mutableState2 = mutableState;
                        Configuration configuration = new Configuration((Configuration) obj);
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalConfiguration;
                        mutableState2.setValue(configuration);
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            androidComposeView.configurationChangeObserver = (Function1) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue3;
            if (objRememberedValue3 == companion.getEmpty()) {
                AndroidUriHandler androidUriHandler = new AndroidUriHandler();
                androidUriHandler.context = context;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(androidUriHandler);
                obj = androidUriHandler;
            }
            final AndroidUriHandler androidUriHandler2 = (AndroidUriHandler) obj;
            AndroidComposeView.ViewTreeOwners viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            SavedStateRegistryOwner savedStateRegistryOwner = viewTreeOwners.savedStateRegistryOwner;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                Class[] clsArr = DisposableSaveableStateRegistry_androidKt.AcceptableClasses;
                View view = (View) androidComposeView.getParent();
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                final String strM = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("SaveableStateRegistry:", strValueOf);
                final SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
                Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey(strM);
                if (bundleConsumeRestoredStateForKey != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : bundleConsumeRestoredStateForKey.keySet()) {
                        linkedHashMap.put(str, bundleConsumeRestoredStateForKey.getParcelableArrayList(str));
                    }
                } else {
                    linkedHashMap = null;
                }
                SaveableStateRegistryImpl saveableStateRegistryImplSaveableStateRegistry = SaveableStateRegistryKt.SaveableStateRegistry(linkedHashMap, new Function1() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(DisposableSaveableStateRegistry_androidKt.canBeSavedToBundle(obj2));
                    }
                });
                try {
                    DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0 disposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0 = new DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0();
                    disposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0.f$0 = saveableStateRegistryImplSaveableStateRegistry;
                    VarHandle.storeStoreFence();
                    savedStateRegistry.registerSavedStateProvider(strM, disposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0);
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Function0 function0 = new Function0() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        if (z) {
                            SavedStateRegistry savedStateRegistry2 = savedStateRegistry;
                            String str2 = strM;
                            SavedStateRegistryImpl savedStateRegistryImpl = savedStateRegistry2.impl;
                            synchronized (savedStateRegistryImpl.lock) {
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                DisposableSaveableStateRegistry disposableSaveableStateRegistry = new DisposableSaveableStateRegistry();
                disposableSaveableStateRegistry.$$delegate_0 = saveableStateRegistryImplSaveableStateRegistry;
                disposableSaveableStateRegistry.onDispose = function0;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(disposableSaveableStateRegistry);
                objRememberedValue4 = disposableSaveableStateRegistry;
            }
            final DisposableSaveableStateRegistry disposableSaveableStateRegistry2 = (DisposableSaveableStateRegistry) objRememberedValue4;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(disposableSaveableStateRegistry2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.Companion.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        DisposableSaveableStateRegistry disposableSaveableStateRegistry3 = disposableSaveableStateRegistry2;
                        AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1 androidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1 = new AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1();
                        androidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1.$saveableStateRegistry$inlined = disposableSaveableStateRegistry3;
                        VarHandle.storeStoreFence();
                        return androidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1$invoke$$inlined$onDispose$1;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.DisposableEffect(Unit.INSTANCE, (Function1) objRememberedValue5, composerStartRestartGroup);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            Object obj2 = objRememberedValue6;
            if (objRememberedValue6 == companion2.getEmpty()) {
                if (((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2)) {
                    DefaultHapticFeedback defaultHapticFeedback = new DefaultHapticFeedback();
                    defaultHapticFeedback.view = androidComposeView;
                    VarHandle.storeStoreFence();
                    noHapticFeedback = defaultHapticFeedback;
                } else {
                    noHapticFeedback = new NoHapticFeedback();
                }
                composerStartRestartGroup.updateRememberedValue(noHapticFeedback);
                obj2 = noHapticFeedback;
            }
            HapticFeedback hapticFeedback = (HapticFeedback) obj2;
            Configuration configuration = (Configuration) mutableState.getValue();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
            }
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            Object obj3 = objRememberedValue7;
            if (objRememberedValue7 == companion2.getEmpty()) {
                ImageVectorCache imageVectorCache = new ImageVectorCache();
                imageVectorCache.map = new HashMap();
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(imageVectorCache);
                obj3 = imageVectorCache;
            }
            ImageVectorCache imageVectorCache2 = (ImageVectorCache) obj3;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            Object obj4 = objRememberedValue8;
            if (objRememberedValue8 == companion2.getEmpty()) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                composerStartRestartGroup.updateRememberedValue(configuration2);
                obj4 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj4;
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            Object obj5 = objRememberedValue9;
            if (objRememberedValue9 == companion2.getEmpty()) {
                AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 = new AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1();
                androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1.$currentConfiguration = configuration3;
                androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1.$imageVectorCache = imageVectorCache2;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1);
                obj5 = androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
            }
            final AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$12 = (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) obj5;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue10 == companion2.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        context.getApplicationContext().registerComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$12);
                        Context context2 = context;
                        AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$13 = androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$12;
                        AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1 androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1 = new AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1(1);
                        androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1.$context$inlined = context2;
                        androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1.$callbacks$inlined = androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$13;
                        VarHandle.storeStoreFence();
                        return androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            EffectsKt.DisposableEffect(imageVectorCache2, (Function1) objRememberedValue10, composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
            }
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            Object obj6 = objRememberedValue11;
            if (objRememberedValue11 == companion2.getEmpty()) {
                ResourceIdCache resourceIdCache = new ResourceIdCache();
                resourceIdCache.resIdPathMap = new MutableIntObjectMap((Object) null);
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(resourceIdCache);
                obj6 = resourceIdCache;
            }
            ResourceIdCache resourceIdCache2 = (ResourceIdCache) obj6;
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            Object obj7 = objRememberedValue12;
            if (objRememberedValue12 == companion2.getEmpty()) {
                AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 = new AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1();
                androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1.$resourceIdCache = resourceIdCache2;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1);
                obj7 = androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1;
            }
            final AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$12 = (AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) obj7;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue13 == companion2.getEmpty()) {
                objRememberedValue13 = new Function1() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        context.getApplicationContext().registerComponentCallbacks(androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$12);
                        Context context2 = context;
                        AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$13 = androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$12;
                        AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1 androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1 = new AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1(0);
                        androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1.$context$inlined = context2;
                        androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1.$callbacks$inlined = androidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$13;
                        VarHandle.storeStoreFence();
                        return androidCompositionLocals_androidKt$obtainResourceIdCache$1$1$invoke$$inlined$onDispose$1;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            EffectsKt.DisposableEffect(resourceIdCache2, (Function1) objRememberedValue13, composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = CompositionLocalsKt.LocalProvidableScrollCaptureInProgress;
            boolean zBooleanValue = ((Boolean) composerStartRestartGroup.consume(dynamicProvidableCompositionLocal)).booleanValue();
            ScrollCapture scrollCapture = androidComposeView.scrollCapture;
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{LocalConfiguration.provides((Configuration) mutableState.getValue()), LocalContext.provides(context), LocalLifecycleOwnerKt.LocalLifecycleOwner.provides(viewTreeOwners.lifecycleOwner), LocalSavedStateRegistryOwnerKt.LocalSavedStateRegistryOwner.provides(savedStateRegistryOwner), SaveableStateRegistryKt.LocalSaveableStateRegistry.provides(disposableSaveableStateRegistry2), LocalView.provides(androidComposeView), LocalImageVectorCache.provides(imageVectorCache2), LocalResourceIdCache.provides(resourceIdCache2), dynamicProvidableCompositionLocal.provides(Boolean.valueOf(zBooleanValue | (scrollCapture != null ? ((Boolean) scrollCapture.scrollCaptureInProgress$delegate.getValue()).booleanValue() : false))), CompositionLocalsKt.LocalHapticFeedback.provides(hapticFeedback)}, ComposableLambdaKt.rememberComposableLambda(1059770793, true, new Function2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj8, Object obj9) {
                    Composer composer2 = (Composer) obj8;
                    int iIntValue = ((Number) obj9).intValue();
                    if (composer2.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
                        }
                        CompositionLocalsKt.ProvideCommonCompositionLocals(androidComposeView, androidUriHandler2, function2, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer2.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj8, Object obj9) {
                    ((Number) obj9).intValue();
                    AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(androidComposeView, function2, (Composer) obj8, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void access$noLocalProvidedFor(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final ProvidableCompositionLocal getLocalLifecycleOwner() {
        return LocalLifecycleOwnerKt.LocalLifecycleOwner;
    }
}
