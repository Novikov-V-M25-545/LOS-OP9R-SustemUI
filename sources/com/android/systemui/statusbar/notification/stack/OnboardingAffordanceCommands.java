package com.android.systemui.statusbar.notification.stack;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParam;
import com.android.systemui.statusbar.notification.stack.domain.interactor.BundleOnboardingInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OnboardingAffordanceCommands implements CoreStartable {
    public final BundleOnboardingInteractor bundleOnboardingInteractor;
    public final CommandRegistry commandRegistry;
    public final SummarizationOnboardingInteractor summarizationOnboardingInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Command extends ParseableCommand {
        public static final /* synthetic */ KProperty[] $$delegatedProperties;
        public final SingleArgParam target$delegate;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Command.class, "target", "getTarget()Lcom/android/systemui/statusbar/notification/stack/OnboardingAffordanceCommands$Target;", 0);
            Reflection.factory.getClass();
            $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        }

        public Command() {
            super("restore_onboarding", "Restores a dismissed notification onboarding affordance.");
            this.target$delegate = required(param("target", "t", "Which onboarding affordance to restore. One of \"bundles\" or \"summaries\".", OnboardingAffordanceCommands$Command$target$2.INSTANCE));
        }

        @Override // com.android.systemui.statusbar.commandline.ParseableCommand
        public final void execute(PrintWriter printWriter) {
            int iOrdinal = ((Target) this.target$delegate.getValue(this, $$delegatedProperties[0])).ordinal();
            OnboardingAffordanceCommands onboardingAffordanceCommands = OnboardingAffordanceCommands.this;
            if (iOrdinal == 0) {
                BundleOnboardingInteractor bundleOnboardingInteractor = onboardingAffordanceCommands.bundleOnboardingInteractor;
                Log.i("NotifBundles", "reviving onboarding");
                SharedPreferences sharedPreferences = (SharedPreferences) bundleOnboardingInteractor.sharedPreferencesInteractor.sharedPreferences.$$delegate_0.getValue();
                if (sharedPreferences == null) {
                    Log.e("NotifBundles", "Could not write to shared preferences");
                    return;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("show_bundle_onboarding", true);
                editorEdit.apply();
                return;
            }
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            SummarizationOnboardingInteractor summarizationOnboardingInteractor = onboardingAffordanceCommands.summarizationOnboardingInteractor;
            Log.i("NotifSummaries", "reviving onboarding");
            SharedPreferences sharedPreferences2 = (SharedPreferences) summarizationOnboardingInteractor.sharedPreferencesInteractor.sharedPreferences.$$delegate_0.getValue();
            if (sharedPreferences2 == null) {
                Log.e("NotifSummaries", "Could not write to shared preferences");
                return;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            editorEdit2.putBoolean("show_summarization_onboarding", true);
            editorEdit2.apply();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class Target {
        public static final /* synthetic */ Target[] $VALUES;
        public static final Target Bundle;
        public static final Target Summarization;

        static {
            Target target = new Target("Bundle", 0);
            Bundle = target;
            Target target2 = new Target("Summarization", 1);
            Summarization = target2;
            Target[] targetArr = {target, target2};
            $VALUES = targetArr;
            EnumEntriesKt.enumEntries(targetArr);
        }

        public static Target valueOf(String str) {
            return (Target) Enum.valueOf(Target.class, str);
        }

        public static Target[] values() {
            return (Target[]) $VALUES.clone();
        }
    }

    public OnboardingAffordanceCommands(CommandRegistry commandRegistry, BundleOnboardingInteractor bundleOnboardingInteractor, SummarizationOnboardingInteractor summarizationOnboardingInteractor) {
        this.commandRegistry = commandRegistry;
        this.bundleOnboardingInteractor = bundleOnboardingInteractor;
        this.summarizationOnboardingInteractor = summarizationOnboardingInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        OnboardingAffordanceCommands$$ExternalSyntheticLambda0 onboardingAffordanceCommands$$ExternalSyntheticLambda0 = new OnboardingAffordanceCommands$$ExternalSyntheticLambda0();
        onboardingAffordanceCommands$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("restore_onboarding", onboardingAffordanceCommands$$ExternalSyntheticLambda0);
    }
}
