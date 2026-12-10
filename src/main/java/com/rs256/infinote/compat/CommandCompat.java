package com.rs256.infinote.compat;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.blocks.BlockInput;
import net.minecraft.commands.arguments.blocks.BlockStateArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
//? if <= 26.3 {
/*import net.minecraft.commands.synchronization.SuggestionProviders;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
*///?} else {
import net.minecraft.commands.suggestions.SuggestAvailableSounds;
import net.minecraft.commands.suggestions.SuggestionProviders;
import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
//? if >=1.19 {
import net.minecraft.commands.CommandBuildContext;
//?}

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class CommandCompat {
    public static SuggestionProvider<CommandSourceStack> soundSuggestionProviders() {
        //? if <=1.21.5 {
        /*return SuggestionProviders.AVAILABLE_SOUNDS;
         *///?} else if <=26.3 {
        /*return SuggestionProviders.cast(SuggestionProviders.AVAILABLE_SOUNDS);
         *///?} else {
        return SuggestAvailableSounds.suggestAvailableSounds();
        //?}
    }

    public static SuggestionProvider<CommandSourceStack> suggestStrings(Supplier<? extends Iterable<String>> values) {
        //? if <=26.3 {
        /*return (commandContext, builder) -> suggestAll(values, builder);
         *///?} else {
        return SuggestionProviders.serverOnly((server, commandContext, builder) -> suggestAll(values, builder));
        //?}
    }

    private static CompletableFuture<Suggestions> suggestAll(Supplier<? extends Iterable<String>> values, SuggestionsBuilder builder) {
        for (String value : values.get()) {
            builder.suggest(value);
        }
        return builder.buildFuture();
    }

    // Holds the command build context, which only exists since 1.19, so command trees stay version agnostic.
    public static final class BuildContext {
        //? if <=1.18.2 {
        /*public BuildContext() {
        }
         *///?} else {
        private final CommandBuildContext context;

        public BuildContext(CommandBuildContext context) {
            this.context = context;
        }
        //?}
    }

    public static RequiredArgumentBuilder<CommandSourceStack, BlockInput> blockArgument(String name, BuildContext buildContext) {
        //? if <=1.18.2 {
        /*return Commands.argument(name, BlockStateArgument.block());
         *///?} else if <= 26.3 {
        /*return Commands.argument(name, BlockStateArgument.block(buildContext.context));
        *///?} else {
        return Commands.argument(name, BlockStateArgument.block());
        //?}
    }

    // Since 26.4, raw brigadier argument types are rejected by Commands.argument; vanilla wrappers must be used instead.
    public static ArgumentType<String> wordArgument() {
        //? if <=26.3 {
        /*return StringArgumentType.word();
         *///?} else {
        return StringArgument.word();
        //?}
    }

    public static ArgumentType<Integer> integerArgument() {
        //? if <=26.3 {
        /*return IntegerArgumentType.integer();
         *///?} else {
        return IntegerArgument.integer();
        //?}
    }

    public static ArgumentType<Integer> integerArgument(int min) {
        //? if <=26.3 {
        /*return IntegerArgumentType.integer(min);
         *///?} else {
        return IntegerArgument.integer(min);
        //?}
    }

    public static ArgumentType<Integer> integerArgument(int min, int max) {
        //? if <=26.3 {
        /*return IntegerArgumentType.integer(min, max);
         *///?} else {
        return IntegerArgument.integer(min, max);
        //?}
    }

    public static ArgumentType<Float> floatArgument(float min) {
        //? if <=26.3 {
        /*return FloatArgumentType.floatArg(min);
         *///?} else {
        return FloatArgument.floatArg(min);
        //?}
    }

    public static void sourceSendSuccess(CommandSourceStack commandSourceStack, Component component, boolean broadcast){
        //? if <=1.19.4 {
        /*commandSourceStack.sendSuccess(component, broadcast);
         *///?} else {
        commandSourceStack.sendSuccess(() -> component, broadcast);
        //?}
    }

    public static BlockPos getBlockPos(CommandContext<CommandSourceStack> commandContext, String string) {
        return commandContext.getArgument(string, Coordinates.class).getBlockPos(commandContext.getSource());
        //return BlockPosArgument.getBlockPos(commandContext, string);
    }
}
