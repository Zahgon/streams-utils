/*
 * Copyright (C) 2017 José Paumard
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

import org.paumard.streams.StreamsUtils;
import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 * <p>
 * Created by José
 */
public class AccumulatingEntriesSpliterator<K, V> implements Spliterator<Map.Entry<K, V>> {

    private BinaryOperator<V> operator;

    private final Spliterator<Map.Entry<K, V>> spliterator;

    private AtomicReference<V> accumulator;

    public static <K, V> AccumulatingEntriesSpliterator<K, V> of(Spliterator<Map.Entry<K, V>> spliterator, BinaryOperator<V> operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AccumulatingEntriesSpliterator(Spliterator<Map.Entry<K, V>> spliterator, BinaryOperator<V> operator) {
        this.spliterator = spliterator;
        this.operator = operator;
    }

    @Override
    public boolean tryAdvance(Consumer<? super Map.Entry<K, V>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<Map.Entry<K, V>> trySplit() {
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
