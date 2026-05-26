/*
 * Copyright (C) 2016 José Paumard
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.paumard.spliterators;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Created by José
 */
public class CrossProductOrderedSpliterator<E> implements Spliterator<Map.Entry<E, E>> {

    private Spliterator<E> spliterator;

    private List<E> buffer = new ArrayList<>();

    private UnaryOperator<Long> estimateSize;

    private final Function<Consumer<? super Map.Entry<E, E>>, BiConsumer<E, E>> function;

    private boolean hasMore = true;

    private Iterator<Map.Entry<E, E>> iterator;

    private boolean consumingIterator = false;

    public static <E> CrossProductOrderedSpliterator<E> ordered(Spliterator<E> spliterator, Comparator<E> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> CrossProductOrderedSpliterator<E> noDoubles(Spliterator<E> spliterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> CrossProductOrderedSpliterator<E> of(Spliterator<E> spliterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CrossProductOrderedSpliterator(Spliterator<E> spliterator, Function<Consumer<? super Map.Entry<E, E>>, BiConsumer<E, E>> function, UnaryOperator<Long> estimateSize) {
        this.spliterator = spliterator;
        this.function = function;
        this.estimateSize = estimateSize;
    }

    @Override
    public boolean tryAdvance(Consumer<? super Map.Entry<E, E>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void fillBuilder(Stream.Builder<Map.Entry<E, E>> builder) {
        BiConsumer<E, E> biConsumer = function.apply(builder::add);
        hasMore = spliterator.tryAdvance(e1 -> {
            buffer.add(e1);
            buffer.forEach(e2 -> biConsumer.accept(e1, e2));
        });
    }

    @Override
    public Spliterator<Map.Entry<E, E>> trySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long estimateSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int characteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
