package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RememberLottieCompositionKt {
    public static final String access$ensureTrailingSlash(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return (str.length() <= 0 || !CharsKt.equals(str.charAt(str.length() + (-1)), '/', false)) ? str.concat("/") : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0168 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$lottieComposition(android.content.Context r16, com.airbnb.lottie.compose.LottieCompositionSpec r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.RememberLottieCompositionKt.access$lottieComposition(android.content.Context, com.airbnb.lottie.compose.LottieCompositionSpec, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final LottieTask lottieTask(Context context, LottieCompositionSpec lottieCompositionSpec, String str) {
        if (lottieCompositionSpec instanceof LottieCompositionSpec.RawRes) {
            return Intrinsics.areEqual(str, "__LottieInternalDefaultCacheKey__") ? LottieCompositionFactory.fromRawRes(((LottieCompositionSpec.RawRes) lottieCompositionSpec).resId, context) : LottieCompositionFactory.fromRawRes(context, str, ((LottieCompositionSpec.RawRes) lottieCompositionSpec).resId);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LottieCompositionResultImpl rememberLottieComposition(LottieCompositionSpec.RawRes rawRes, String str, Composer composer, int i) {
        LottieCompositionSpec.RawRes rawRes2;
        if ((i & 16) != 0) {
            str = "__LottieInternalDefaultCacheKey__";
        }
        String str2 = str;
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new RememberLottieCompositionKt$rememberLottieComposition$1$1(3, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        Function3 function3 = (Function3) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:82)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        boolean zChanged = composer.changed(rawRes);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            LottieCompositionResultImpl lottieCompositionResultImpl = new LottieCompositionResultImpl();
            lottieCompositionResultImpl.compositionDeferred = CompletableDeferredKt.CompletableDeferred$default();
            lottieCompositionResultImpl.value$delegate = SnapshotStateKt.mutableStateOf$default(null);
            lottieCompositionResultImpl.error$delegate = SnapshotStateKt.mutableStateOf$default(null);
            LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda0 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(0);
            lottieCompositionResultImpl$$ExternalSyntheticLambda0.f$0 = lottieCompositionResultImpl;
            VarHandle.storeStoreFence();
            SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda0);
            LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda02 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(1);
            lottieCompositionResultImpl$$ExternalSyntheticLambda02.f$0 = lottieCompositionResultImpl;
            VarHandle.storeStoreFence();
            lottieCompositionResultImpl.isComplete$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda02);
            LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda03 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(2);
            lottieCompositionResultImpl$$ExternalSyntheticLambda03.f$0 = lottieCompositionResultImpl;
            VarHandle.storeStoreFence();
            SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda03);
            LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda04 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(3);
            lottieCompositionResultImpl$$ExternalSyntheticLambda04.f$0 = lottieCompositionResultImpl;
            VarHandle.storeStoreFence();
            lottieCompositionResultImpl.isSuccess$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda04);
            VarHandle.storeStoreFence();
            objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(lottieCompositionResultImpl);
            composer.updateRememberedValue(objRememberedValue2);
        }
        MutableState mutableState = (MutableState) objRememberedValue2;
        boolean zChanged2 = composer.changed(rawRes) | composer.changed(str2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
            composer.updateRememberedValue(lottieTask(context, rawRes, str2));
        }
        boolean zChanged3 = composer.changed(mutableState) | composer.changedInstance(function3) | composer.changedInstance(context) | composer.changedInstance(rawRes) | composer.changed((Object) null) | composer.changed("fonts/") | composer.changed(".ttf") | composer.changed(str2);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue4 == companion.getEmpty()) {
            rawRes2 = rawRes;
            Object rememberLottieCompositionKt$rememberLottieComposition$3$1 = new RememberLottieCompositionKt$rememberLottieComposition$3$1(function3, context, rawRes2, null, "fonts/", ".ttf", str2, mutableState, null);
            composer.updateRememberedValue(rememberLottieCompositionKt$rememberLottieComposition$3$1);
            objRememberedValue4 = rememberLottieCompositionKt$rememberLottieComposition$3$1;
        } else {
            rawRes2 = rawRes;
        }
        EffectsKt.LaunchedEffect(rawRes2, str2, (Function2) objRememberedValue4, composer);
        LottieCompositionResultImpl lottieCompositionResultImpl2 = (LottieCompositionResultImpl) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieCompositionResultImpl2;
    }
}
