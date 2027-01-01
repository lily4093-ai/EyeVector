package com.eyevector;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Bounded integer argument that carries its own suggestions.
 *
 * Since Minecraft 26.4, NeoForge rejects lambda providers passed to {@code .suggests(...)} on client
 * commands ("Invalid suggestion type") and crashes on login, so suggestions live in the argument type.
 * Tooltips use the key {@code tooltipPrefix + value}.
 */
record SuggestedInteger(IntegerArgumentType range, String tooltipPrefix, List<Integer> values) implements ArgumentType<Integer> {
	static SuggestedInteger of(int min, int max, String tooltipPrefix, Integer... values) {
		return new SuggestedInteger(IntegerArgumentType.integer(min, max), tooltipPrefix, List.of(values));
	}

	@Override
	public Integer parse(StringReader reader) throws CommandSyntaxException {
		return range.parse(reader);
	}

	@Override
	public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
		for (int value : values) {
			builder.suggest(value, Component.translatable(tooltipPrefix + value));
		}
		return builder.buildFuture();
	}
}
