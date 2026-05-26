/*
 * Copyright (C) 2015 José Paumard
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
import java.util.Objects;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * Created by José
 */
public class TraversingSpliterator<E> implements Spliterator<Stream<E>> {

    private final Spliterator<E>[] spliterators;

    private final AtomicBoolean firstGroup = new AtomicBoolean(true);

    @SafeVarargs
    public static <E> TraversingSpliterator<E> of(Spliterator<E>... spliterators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    private TraversingSpliterator(Spliterator<E>... spliterators) {
        this.spliterators = spliterators;
    }

    @Override
    public boolean tryAdvance(Consumer<? super Stream<E>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<Stream<E>> trySplit() {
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
